/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.entity;

import java.util.Set;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface MatchRepository extends CrudRepository<MatchEntity, Long> {

  @Query("SELECT CONCAT(m.user1, '|', m.user2) FROM matches m")
  Set<String> findAllUserPairs();
}
