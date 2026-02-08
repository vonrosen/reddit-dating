/*
  Copyright 2025, Upvote Dating. All rights reserved.
*/
package org.affinity.rdating.util;

import java.util.*;

public class Graph<T> {

  private static final List<?> EMPTY = Collections.emptyList();
  private final Map<T, List<T>> adjacencyList = new HashMap<>();

  public void addEdge(T from, T to) {
    adjacencyList.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
  }

  @SuppressWarnings("unchecked")
  public List<T> edges(T value) {
    List<T> edges = adjacencyList.get(value);
    return edges != null ? edges : (List<T>) EMPTY;
  }

  public Set<T> vertices() {
    return adjacencyList.keySet();
  }
}
