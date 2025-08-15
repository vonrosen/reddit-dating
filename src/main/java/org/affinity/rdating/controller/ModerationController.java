/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import org.affinity.rdating.service.ModerationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Moderation", description = "APIs for moderating posts in subreddit")
@RestController
public class ModerationController {

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  @Value("${apiKey}")
  private String configuredApiKey;

  private final ModerationService moderationService;

  public ModerationController(ModerationService moderationService) {
    this.moderationService = moderationService;
  }

  @Operation(summary = "Remove nsfw posts", description = "Removes posts marked as over 18.")
  @PostMapping("/removeNsfw")
  public ResponseEntity<Void> removeNsfw(@RequestParam("apiKey") String apiKey)
      throws IOException, InterruptedException {
    if (!apiKey.equals(configuredApiKey)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    moderationService.removeNsfw(subreddit);
    return ResponseEntity.ok().build();
  }

  @Operation(summary = "Remove duplicate posts", description = "Removes duplicate posts.")
  @PostMapping("/removeDuplicates")
  public ResponseEntity<Void> removeDuplicates(@RequestParam("apiKey") String apiKey)
      throws IOException, InterruptedException {
    if (!apiKey.equals(configuredApiKey)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    moderationService.removeDuplicates(subreddit);
    return ResponseEntity.ok().build();
  }
}
