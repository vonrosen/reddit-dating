/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.affinity.rdating.client.RedditClient;
import org.affinity.rdating.client.UserAuthToken;
import org.affinity.rdating.model.*;
import org.springframework.stereotype.Service;

@Service
public class UpVoteService {

  private static final int MAX_PAGES = 10;

  private final RedditClient redditClient;
  private final AuthorizationService authorizationService;

  public UpVoteService(RedditClient redditClient, AuthorizationService authorizationService) {
    this.redditClient = redditClient;
    this.authorizationService = authorizationService;
  }

  public List<Upvote> getUpvotes(Author author, String subreddit)
      throws IOException, InterruptedException {
    UserAuthToken userAuthToken = authorizationService.getUserAuthToken(author);
    List<Upvote> upvotes = new ArrayList<>();
    String after = null;
    int page = 0;
    do {
      UpvotesAndAfter upvotesAndAfter = redditClient.getUpvotes(userAuthToken, after, 100);
      upvotesAndAfter.upvotes().stream()
          .filter(upvote -> upvote.subreddit().equals(subreddit))
          .filter(upvote -> !upvote.author().equals(author))
          .forEach(upvotes::add);
      after = upvotesAndAfter.after();
      page++;
    } while (after != null && page < MAX_PAGES);
    return upvotes;
  }
}
