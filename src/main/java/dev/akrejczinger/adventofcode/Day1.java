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

        List<IdCount> result = threeMostCommon(lines);
        System.out.println("Three most common: " + result);
        System.out.println("Multiplied: " +
            (result.get(0).id() * result.get(1).id() * result.get(2).id())
        );
    }

    private static List<IdCount> threeMostCommon(List<String> lines) {
        Map<Integer, Integer> counts = countIds(lines);

        List<IdCount> keyValuePairs = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry: counts.entrySet()) {
            keyValuePairs.add(new IdCount(entry.getKey(), entry.getValue()));
        }

        keyValuePairs.sort((a, b) -> Integer.compare(b.count(), a.count()));

        List<IdCount> result = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            result.add(keyValuePairs.get(i));
        }
        return result;
    }

    private static Map<Integer, Integer> countIds (List<String> lines) {
        Map<Integer, Integer> result = new HashMap<>();
        for (String line : lines) {
            int id = Integer.parseInt(line);
            int count = result.getOrDefault(id, 0);
            result.put(id, count + 1);
        }
        return result;
    }

    private static List<String> readLines(Path path) {
        try {
            return Files.readAllLines(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + path, e);
        }
    }
}
