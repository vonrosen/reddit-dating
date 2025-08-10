/*
  Copyright 2025, RDating. All rights reserved.
*/
package org.affinity.rdating.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.io.IOException;
import org.affinity.rdating.service.HtmlPageService;
import org.affinity.rdating.service.RegistrationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.query.Param;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Registration", description = "APIs for registering users in subreddit")
@RestController
public class RegistrationController {

  private final RegistrationService registrationService;
  private final HtmlPageService htmlPageService;

  @Value("${reddit.subreddit.name}")
  private String subreddit;

  @Value("${reddit.redirect.baseUrl}")
  private String redditUrl;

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
        htmlPageService.getWelcomeScreenHtml(String.format("%s/r/%s", redditUrl, subreddit));
    return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(html);
  }

  @Operation(summary = "Add users", description = "Add new users.")
  @PostMapping("/addUsers")
  public void addUsers() throws IOException, InterruptedException {
    registrationService.addUsers(subreddit);
  }

  @Operation(
      summary = "Send registration message",
      description = "Sends registration message to new users.")
  @PostMapping("/sendRegistrationMessages")
  public void sendRegistrationMessages() {
    registrationService.sendRegistrationMessages(subreddit);
  }
}
