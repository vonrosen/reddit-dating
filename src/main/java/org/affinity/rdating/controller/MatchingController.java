/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.controller;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import org.affinity.rdating.service.MatchingService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@OpenAPIDefinition(servers = {@Server(url = "/", description = "Default Server URL")})
@Tag(name = "Matching", description = "APIs for matching users in subreddit")
@RestController
public class MatchingController {

  private final MatchingService matchingService;

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  @Value("${apiKey}")
  private String configuredApiKey;

  public MatchingController(MatchingService matchingService) {
    this.matchingService = matchingService;
  }

  @Operation(
      summary = "Run matching algorithm",
      description = "Triggers the matching process for the configured subreddit.")
  @PostMapping("/match")
  public ResponseEntity<Void> match(@RequestParam("apiKey") String apiKey)
      throws IOException, InterruptedException {
    if (!apiKey.equals(configuredApiKey)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    matchingService.match(subreddit);
    return ResponseEntity.ok().build();
  }
}
