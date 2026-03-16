package com.systemdesign.hashmap;

import java.util.*;

public class AutocompleteSystem {

    private Map<String, Integer> frequency = new HashMap<>();

    public void addQuery(String query) {
        frequency.put(query,
                frequency.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        PriorityQueue<String> pq =
                new PriorityQueue<>((a, b) ->
                        frequency.get(b) - frequency.get(a));

        for (String query : frequency.keySet()) {

            if (query.startsWith(prefix)) {
                pq.add(query);
            }
        }

        List<String> result = new ArrayList<>();

        for (int i = 0; i < 10 && !pq.isEmpty(); i++) {
            result.add(pq.poll());
        }

        return result;
    }
}