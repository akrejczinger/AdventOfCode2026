package dev.akrejczinger.adventofcode.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record MultiMap(Map<Integer, List<Integer>> hashmap) {
    public MultiMap() {
        this(new HashMap<>());
    }

    public void add(int key, int value) {
        // Add connection in both directions
        hashmap.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
        hashmap.computeIfAbsent(value, k -> new ArrayList<>()).add(key);
    }

    public List<Integer> get(int key) {
        return hashmap.getOrDefault(key, List.of());
    }
}
