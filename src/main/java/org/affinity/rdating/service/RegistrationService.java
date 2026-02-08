/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import jakarta.transaction.Transactional;
import java.io.IOException;
import java.time.Instant;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.affinity.rdating.client.RedditClient;
import org.affinity.rdating.client.UserAuthToken;
import org.affinity.rdating.entity.PostEntity;
import org.affinity.rdating.entity.PostRepository;
import org.affinity.rdating.entity.UserEntity;
import org.affinity.rdating.entity.UserRepository;
import org.affinity.rdating.model.Author;
import org.affinity.rdating.model.Post;
import org.affinity.rdating.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {
  private static final Logger logger = LoggerFactory.getLogger(RegistrationService.class);

  private final PostService postService;
  private final UserRepository userRepository;
  private final PostRepository postRepository;
  private final NotificationService notificationService;
  private final RedditClient redditClient;

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  public RegistrationService(
      PostService postService,
      UserRepository userRepository,
      PostRepository postRepository,
      NotificationService notificationService,
      RedditClient redditClient) {
    this.postService = postService;
    this.userRepository = userRepository;
    this.postRepository = postRepository;
    this.notificationService = notificationService;
    this.redditClient = redditClient;
  }

  @Transactional
  @Scheduled(cron = "0 */5 * * * *") // every 5 minutes starting at the beginning of the hour
  public void addUsers() throws IOException, InterruptedException {
    Set<Post> posts =
        postService.getPostsFromRedditNewestFirst(subreddit).stream()
            .filter(CollectionUtils.distinctByKey(Post::author))
            .collect(Collectors.toSet());
    logger.info("Fetched {} posts from subreddit: {}", posts.size(), subreddit);
    Set<String> postUserNames =
        posts.stream().map(post -> post.author().username()).collect(Collectors.toSet());
    Map<Author, UserEntity> authorToUserDb =
        userRepository.findByUserNameInWithPosts(postUserNames).stream()
            .collect(
                Collectors.toMap(
                    userEntity -> new Author(userEntity.getUserName()), Function.identity()));
    logger.info("Fetched {} existing users from db", authorToUserDb.size());
    // handle user deleting old post and adding a new one
    posts.stream()
        .filter(post -> authorToUserDb.containsKey(post.author()))
        .filter(
            post -> !post.id().id().equals(authorToUserDb.get(post.author()).getPost().getPostId()))
        .forEach(
            post -> {
              logger.info(
                  "Updating post for user: {} to new post id {}",
                  post.author().username(),
                  post.id().id());
              PostEntity postEntity = authorToUserDb.get(post.author()).getPost();
              postEntity.setPostId(post.id().id());
              postEntity.setTitle(post.title());
              postEntity.setPermalink(post.permaLink());
              postEntity.setUpdatedAt(Instant.now());
              postRepository.save(postEntity);
            });
    posts.stream()
        .filter(post -> !authorToUserDb.containsKey(post.author()))
        .forEach(
            post -> {
              UserEntity userEntity = new UserEntity(post.author().username());
              PostEntity postEntity =
                  new PostEntity(userEntity, post.id().id(), post.title(), post.permaLink());
              postRepository.save(postEntity);
              logger.info("Added new user: {}", post.author().username());
            });
  }

  @Scheduled(cron = "0 3/5 * * * *") // every 5 minutes starting at the third minute of the hour
  public void sendRegistrationMessages() {
    userRepository
        .findByRegistrationMessageSentAtIsNull()
        .forEach(
            userEntity -> {
              try {
                UUID uuid = UUID.randomUUID();
                notificationService.sendRegistrationMessage(
                    subreddit, new Author(userEntity.getUserName()), uuid);
                userEntity.setRegistrationMessageSentAt(Instant.now());
                userEntity.setAuthRequestStateToken(uuid.toString());
                userRepository.save(userEntity);
                logger.info("Sent registration message to user: {}", userEntity.getUserName());
              } catch (IOException | InterruptedException e) {
                logger.error(
                    "Failed to send registration message to user: {}", userEntity.getUserName(), e);
              }
            });
  }

  public void register(String subreddit, String state, String code)
      throws IOException, InterruptedException {
    UserEntity userEntity = userRepository.findByAuthRequestStateToken(state).orElseThrow();
    UserAuthToken userAuthToken =
        redditClient.getUserAuthTokenFromCode(code, new Author(userEntity.getUserName()));
    userEntity.setAuthToken(userAuthToken.getAccessToken());
    userEntity.setRefreshToken(userAuthToken.getRefreshToken());
    userEntity.setAuthTokenExpiresAt(userAuthToken.getExpires());
    userEntity.setAuthTokenType(userAuthToken.getTokenType());
    userEntity.setAuthTokenScope(userAuthToken.getScope());
    userEntity.setRegisteredAt(Instant.now());
    userRepository.save(userEntity);
    notificationService.sendRegisteredMessage(subreddit, new Author(userEntity.getUserName()));
    logger.info("User {} registered successfully", userEntity.getUserName());
  }
}
