/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import java.io.IOException;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import org.affinity.rdating.entity.*;
import org.affinity.rdating.model.*;
import org.affinity.rdating.util.Graph;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MatchingService {
  private static final Logger logger = LoggerFactory.getLogger(MatchingService.class);

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  private final MatchRepository matchRepository;
  private final UpVoteService upVoteService;
  private final NotificationService notificationService;
  private final UserRepository userRepository;

  public MatchingService(
      UpVoteService upVoteService,
      MatchRepository matchRepository,
      NotificationService notificationService,
      UserRepository userRepository) {
    this.upVoteService = upVoteService;
    this.matchRepository = matchRepository;
    this.notificationService = notificationService;
    this.userRepository = userRepository;
  }

  @Scheduled(cron = "0 0 */2 * * *") // every 2 hours
  public void match() throws IOException, InterruptedException {
    List<Post> posts =
        userRepository.findRegisteredUsersWithPosts().stream()
            .map(UserEntity::getPost)
            .map(PostEntity::toPost)
            .toList();
    logger.info("Fetched {} posts from subreddit: {}", posts.size(), subreddit);
    Map<Author, List<Post>> authorToPosts =
        posts.stream().collect(Collectors.groupingBy(Post::author));
    Graph<Post> graph = buildGraph(subreddit, posts, authorToPosts);
    Set<Match> matches = findMatches(graph);
    removeExistingMatches(matches);
    logger.info("Found {} matches in subreddit: {}", matches.size(), subreddit);
    sendMatchMessages(subreddit, matches);
  }

  private void sendMatchMessages(String subreddit, Set<Match> matches)
      throws IOException, InterruptedException {
    for (Match match : matches) {
      matchRepository.save(
          new MatchEntity(
              match.post1().author().username(),
              match.post2().author().username(),
              match.post1().permaLink(),
              match.post2().permaLink(),
              Instant.now()));
      notificationService.sendMatchMessage(
          subreddit, match.post1().author(), match.post2().author(), match.post2().permaLink());
      notificationService.sendMatchMessage(
          subreddit, match.post2().author(), match.post1().author(), match.post1().permaLink());
      logger.info("New match found: {} and {}", match.post1().author(), match.post2().author());
    }
  }

  private void removeExistingMatches(Set<Match> existingMatches) {
    Set<String> existingPairs = matchRepository.findAllUserPairs();
    existingMatches.removeIf(
        match -> {
          String key = match.post1().author().username() + "|" + match.post2().author().username();
          boolean exists = existingPairs.contains(key);
          if (exists) {
            logger.info(
                "Users have already been matched: {} and {}",
                match.post1().author().username(),
                match.post2().author().username());
          }
          return exists;
        });
  }

  private Set<Match> findMatches(Graph<Post> graph) {
    Set<Match> matches = new HashSet<>();
    for (Post post : graph.vertices()) {
      Set<Post> postMatches = match(post, graph);
      postMatches.remove(post);
      for (Post matchedPost : postMatches) {
        Post first;
        Post second;
        if (post.compareTo(matchedPost) <= 0) {
          first = post;
          second = matchedPost;
        } else {
          first = matchedPost;
          second = post;
        }
        matches.add(new Match(first, second));
      }
    }
    return matches;
  }

  private Set<Post> match(Post post, Graph<Post> graph) {
    Set<Post> matches = new HashSet<>();
    for (Post edge : graph.edges(post)) {
      Set<Author> authors =
          graph.edges(edge).stream().map(Post::author).collect(Collectors.toSet());

      if (authors.contains(post.author())) {
        matches.add(edge);
      }
    }
    return matches;
  }

  private Graph<Post> buildGraph(
      String subreddit, List<Post> posts, Map<Author, List<Post>> authorToPosts) {
    Graph<Post> graph = new Graph<>();
    int threadCount = Math.min(posts.size(), Runtime.getRuntime().availableProcessors());
    if (threadCount <= 1) {
      for (Post post : posts) {
        addEdgesFromUpVotes(subreddit, post, authorToPosts, graph);
      }
      return graph;
    }
    ExecutorService executor = Executors.newFixedThreadPool(threadCount);
    try {
      List<Future<List<Map.Entry<Post, Post>>>> futures = new ArrayList<>();
      for (Post post : posts) {
        futures.add(executor.submit(() -> collectEdgesFromUpVotes(subreddit, post, authorToPosts)));
      }
      for (Future<List<Map.Entry<Post, Post>>> future : futures) {
        try {
          List<Map.Entry<Post, Post>> edges = future.get();
          for (Map.Entry<Post, Post> edge : edges) {
            graph.addEdge(edge.getKey(), edge.getValue());
          }
        } catch (ExecutionException e) {
          logger.error("Error collecting edges", e.getCause());
        } catch (InterruptedException e) {
          Thread.currentThread().interrupt();
          logger.error("Interrupted while collecting edges", e);
          break;
        }
      }
    } finally {
      executor.shutdown();
    }
    return graph;
  }

  private List<Map.Entry<Post, Post>> collectEdgesFromUpVotes(
      String subreddit, Post post, Map<Author, List<Post>> authorToPosts) {
    List<Upvote> upvotes;
    try {
      upvotes = upVoteService.getUpvotes(post.author(), subreddit);
    } catch (Exception e) {
      logger.error(
          "Error fetching upvotes for post: {} author: {}", post.id(), post.author().username(), e);
      return Collections.emptyList();
    }
    logger.info("Fetched {} upvotes for author: {}", upvotes.size(), post.author().username());
    List<Map.Entry<Post, Post>> edges = new ArrayList<>();
    for (Upvote upvote : upvotes) {
      List<Post> posts = authorToPosts.get(upvote.author());
      if (posts != null) {
        edges.add(Map.entry(post, posts.getFirst()));
      }
    }
    return edges;
  }

  private void addEdgesFromUpVotes(
      String subreddit, Post post, Map<Author, List<Post>> authorToPosts, Graph<Post> graph) {
    List<Upvote> upvotes;
    try {
      upvotes = upVoteService.getUpvotes(post.author(), subreddit);
    } catch (Exception e) {
      logger.error(
          "Error fetching upvotes for post: {} author: {}", post.id(), post.author().username(), e);
      return;
    }
    logger.info("Fetched {} upvotes for author: {}", upvotes.size(), post.author().username());
    for (Upvote upvote : upvotes) {
      List<Post> posts = authorToPosts.get(upvote.author());
      if (posts != null) {
        graph.addEdge(post, posts.getFirst());
      }
    }
  }
}
