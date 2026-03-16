package com.systemdesign.hashmap;

import java.util.*;

public class PlagiarismDetector {

    private Map<String, Set<String>> ngramIndex = new HashMap<>();

    public void indexDocument(String docId, String text) {

        String[] words = text.split(" ");
        int n = 5;

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder ngram = new StringBuilder();

            for (int j = 0; j < n; j++) {
                ngram.append(words[i + j]).append(" ");
            }

            ngramIndex
                    .computeIfAbsent(ngram.toString(), k -> new HashSet<>())
                    .add(docId);
        }
    }

    public int findMatches(String text) {

        String[] words = text.split(" ");
        int n = 5;
        int matches = 0;

        for (int i = 0; i <= words.length - n; i++) {

            String ngram = String.join(" ",
                    Arrays.copyOfRange(words, i, i + n));

            if (ngramIndex.containsKey(ngram)) {
                matches++;
            }
        }

        return matches;
    }
}