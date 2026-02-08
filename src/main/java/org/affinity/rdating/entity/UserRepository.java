/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.entity;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

  List<UserEntity> findByRegistrationMessageSentAtIsNull();

  List<UserEntity> findByRegisteredAtIsNotNull();

  @Query("SELECT u FROM UserEntity u JOIN FETCH u.post WHERE u.registeredAt IS NOT NULL")
  List<UserEntity> findRegisteredUsersWithPosts();

  @Query("SELECT u FROM UserEntity u LEFT JOIN FETCH u.post WHERE u.userName IN :userNames")
  List<UserEntity> findByUserNameInWithPosts(Set<String> userNames);

  Optional<UserEntity> findByAuthRequestStateToken(String authRequestStateToken);

  Optional<UserEntity> findByUserName(String userName);

  void deleteByUserName(String userName);

  boolean existsByUserName(String userName);
}
