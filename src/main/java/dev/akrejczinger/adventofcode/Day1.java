package dev.akrejczinger.adventofcode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Day1 {
    static final Path INPUT_PATH = Path.of("./data/day1.txt");
    private record IdCount(int id, int count) {}

    public static void main(String[] args) {
        List<String> lines = readLines(INPUT_PATH);
        List<IdCount> sorted = sortedCountIds(lines);

        List<IdCount> mostCommon = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            mostCommon.add(sorted.get(i));
        }
        System.out.println("Three most common: " + mostCommon);
        System.out.println("Multiplied: " +
            (mostCommon.get(0).id() * mostCommon.get(1).id() * mostCommon.get(2).id())
        );

        List<IdCount> leastCommon = new ArrayList<>();
        int resultSize = sorted.size();
        for (int i = resultSize - 1; i >= resultSize - 3; i--) {
            leastCommon.add(sorted.get(i));
        }

        System.out.println("------------------------------------");
        System.out.println("Three least common: " + leastCommon);
        System.out.println("Multiplied: " +
            (leastCommon.get(0).id() * leastCommon.get(1).id() * leastCommon.get(2).id())
        );
    }

    private static List<IdCount> sortedCountIds (List<String> lines) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (String line : lines) {
            int id = Integer.parseInt(line);
            int count = counts.getOrDefault(id, 0);
            counts.put(id, count + 1);
        }

        List<IdCount> keyValuePairs = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: counts.entrySet()) {
            keyValuePairs.add(new IdCount(entry.getKey(), entry.getValue()));
        }

        keyValuePairs.sort((a, b) -> Integer.compare(b.count(), a.count()));
        return keyValuePairs;
    }

    private static List<String> readLines(Path path) {
        try {
            return Files.readAllLines(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + path, e);
        }
    }
}
