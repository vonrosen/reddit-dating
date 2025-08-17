/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import org.affinity.rdating.service.HtmlPageService;
import org.affinity.rdating.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Registration", description = "APIs for registering users in subreddit")
@RestController
public class RegistrationController {

  private final RegistrationService registrationService;
  private final HtmlPageService htmlPageService;

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  @Value("${reddit.baseUrl}")
  private String redditUrl;

  @Value("${apiKey}")
  private String configuredApiKey;

  @Autowired private Environment env;

  public RegistrationController(
      RegistrationService registrationService, HtmlPageService htmlPageService) {
    this.registrationService = registrationService;
    this.htmlPageService = htmlPageService;
  }

  @Operation(summary = "Register user", description = "Registers a new user in the subreddit.")
  @GetMapping(value = "/register", produces = MediaType.TEXT_HTML_VALUE)
  public ResponseEntity<String> register(@Param("state") String state, @Param("code") String code)
      throws IOException, InterruptedException {
    registrationService.register(subreddit, state, code);
    String html =
        htmlPageService.getWelcomeScreenHtml2(String.format("%s/r/%s", redditUrl, subreddit));
    return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
  }

  @Operation(summary = "Add users", description = "Add new users.")
  @PostMapping("/addUsers")
  public ResponseEntity<Void> addUsers(@RequestParam("apiKey") String apiKey)
      throws IOException, InterruptedException {
    if (!apiKey.equals(configuredApiKey)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    registrationService.addUsers(subreddit);
    return ResponseEntity.ok().build();
  }

  @Operation(
      summary = "Send registration message",
      description = "Sends registration message to new users.")
  @PostMapping("/sendRegistrationMessages")
  public ResponseEntity<Void> sendRegistrationMessages(@RequestParam("apiKey") String apiKey) {
    if (!apiKey.equals(configuredApiKey)) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    registrationService.sendRegistrationMessages(subreddit);
    return ResponseEntity.ok().build();
  }
}
