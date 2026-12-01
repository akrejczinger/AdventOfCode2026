package dev.akrejczinger.adventofcode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Key;
import java.util.*;

public class Day1 {
    static final String inputPath = "./data/day1.txt";

    public static void main(String[] args) {
        List<String> lines = readLines(Path.of(inputPath));

        System.out.println("First 3 lines:");
        for (int i = 0; i < 3; i++) {
            System.out.println(lines.get(i));
        }

        int[] result = threeMostCommon(lines);
        System.out.println("Three most common ids: " + Arrays.toString(result));
        System.out.println("Multiplied: " + (result[0] * result[1] * result[2]));
    }

    private static int[] threeMostCommon(List<String> lines) {
        Map<Integer, Integer> counts = countIds(lines);
        // Using primitive lists because Java sucks and List is hard to get working
        // TODO ask an AI reviewer to help me do it better
        int[] resultIds = {99_999, 99_999, 99_999};
        int[] resultCounts = {0, 0, 0};
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int id = entry.getKey();
            int count = entry.getValue();
            if (count >= resultCounts[2]) { // biggest
                // rotate results, insert at the end
                resultIds[0] = resultIds[1];
                resultIds[1] = resultIds[2];
                resultIds[2] = id;

                resultCounts[0] = resultCounts[1];
                resultCounts[1] = resultCounts[2];
                resultCounts[2] = count;
            } else if (count >= resultCounts[1]) { // middle
                // only rotate middle
                resultIds[0] = resultIds[1];
                resultIds[1] = id;

                resultCounts[0] = resultCounts[1];
                resultCounts[1] = count;
            } else if (count >= resultCounts[0]) {
                resultIds[0] = id;
                resultCounts[0] = count;
            }
        }

        return resultIds;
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
