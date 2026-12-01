package dev.akrejczinger.adventofcode;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    static final String inputPath = "./data/day1.txt";

    public static void main(String[] args) {
        List<String> lines = readLines(Path.of(inputPath));

        System.out.println("First 3 lines:");
        for (int i = 0; i < 3; i++) {
            System.out.println(lines.get(i));
        }
    }

    private static List<String> readLines(Path path) {
        try {
            return Files.readAllLines(path);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read " + path, e);
        }
    }
}
