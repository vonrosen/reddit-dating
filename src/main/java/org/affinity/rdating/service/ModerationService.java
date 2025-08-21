/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import java.io.IOException;
import org.affinity.rdating.model.Post;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ModerationService {

  private static final Logger logger = LoggerFactory.getLogger(ModerationService.class);

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  private final PostService postService;

  public ModerationService(PostService postService) {
    this.postService = postService;
  }

  public void removeNsfw() throws IOException, InterruptedException {
    postService.getPostsFromRedditNewestFirst(subreddit).stream()
        .filter(Post::isNSFW)
        .forEach(
            post -> {
              try {
                postService.removePost(post.id(), "nsfw");
              } catch (IOException | InterruptedException e) {
                logger.error("Failed to remove NSFW post: {}", post.id(), e);
              }
            });
  }

  @Scheduled(cron = "0 32 */2 * * *") // every 2 hours
  public void removeDuplicates() throws IOException, InterruptedException {
    postService
        .getDuplicatePosts(subreddit)
        .forEach(
            post -> {
              try {
                postService.removePost(post.id(), "duplicate");
              } catch (IOException | InterruptedException e) {
                logger.error("Failed to remove duplicate post: {}", post.id(), e);
              }
            });
  }
}
