/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import org.affinity.rdating.client.RedditClient;
import org.affinity.rdating.client.UserAuthToken;
import org.affinity.rdating.entity.UserEntity;
import org.affinity.rdating.entity.UserRepository;
import org.affinity.rdating.model.Author;
import org.springframework.stereotype.Service;

@Service
public class AuthorizationService {

  private final RedditClient redditClient;
  private final UserRepository userRepository;
  private final ConcurrentHashMap<String, UserAuthToken> tokenCache = new ConcurrentHashMap<>();

  public AuthorizationService(RedditClient redditClient, UserRepository userRepository) {
    this.redditClient = redditClient;
    this.userRepository = userRepository;
  }

  public UserAuthToken getUserAuthToken(Author author) throws IOException, InterruptedException {
    UserAuthToken cached = tokenCache.get(author.username());
    if (cached != null && !cached.expired()) {
      return cached;
    }
    UserEntity userEntity = userRepository.findByUserName(author.username()).orElseThrow();
    if (!userEntity.getUserAuthToken().expired()) {
      UserAuthToken token = userEntity.getUserAuthToken();
      tokenCache.put(author.username(), token);
      return token;
    }
    UserAuthToken userAuthToken =
        redditClient.getUserAuthTokenFromRefreshToken(userEntity.getUserAuthToken());
    userEntity.setAuthToken(userAuthToken.getAccessToken());
    userEntity.setAuthTokenExpiresAt(userAuthToken.getExpires());
    userRepository.save(userEntity);
    tokenCache.put(author.username(), userAuthToken);
    return userAuthToken;
  }
}
