/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.service;

import jakarta.annotation.PreDestroy;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.affinity.rdating.entity.RedditMetricRepository;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class RedditMetricService {
  private final ConcurrentHashMap<Integer, AtomicInteger> hourlyCount = new ConcurrentHashMap<>();
  private final RedditMetricRepository redditMetricRepository;

  public RedditMetricService(RedditMetricRepository redditMetricRepository) {
    this.redditMetricRepository = redditMetricRepository;
  }

  @Async
  public void addCount() {
    int hour = Instant.now().atZone(ZoneId.of("UTC")).getHour();
    hourlyCount.computeIfAbsent(hour, h -> new AtomicInteger(0)).incrementAndGet();
  }

  // @Scheduled(cron = "0 0 * * * *") // every hour
  @Scheduled(cron = "0 * * * * *") // every minute
  public void scheduledWrite() {
    writeAndClear();
  }

  @PreDestroy
  public void onShutdown() {
    writeAndClear();
  }

  public void writeAndClear() {
    List<Integer> keys = new ArrayList<>(hourlyCount.keySet());
    for (Integer hour : keys) {
      AtomicInteger count = hourlyCount.remove(hour);
      if (count != null) {
        persist(hour, count.get());
      }
    }
  }

  private void persist(int hour, int count) {
    Instant hourInstant =
        ZonedDateTime.now(ZoneId.of("UTC"))
            .withHour(hour)
            .withMinute(0)
            .withSecond(0)
            .withNano(0)
            .toInstant();
    redditMetricRepository.upsertByHour(hourInstant, count);
  }
}
