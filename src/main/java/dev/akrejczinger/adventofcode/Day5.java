package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.FancyMicrowave;
import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day5 {
    static final Path INPUT_PATH = Path.of("./data/day5.txt");

    public static void main(String[] args) {
//        // Shorter test
//        List<String> lines = List.of("[9] [*9] [/2] [1->9] [oct] [bksp]");
        List<String> lines = Util.readLines(INPUT_PATH);
        List<String> buttons = List.of(lines.getFirst().split(" "));
//        part1(buttons);
        part2(buttons);
    }

    public static void part2(List<String> buttons) {
        FancyMicrowave m = new FancyMicrowave(buttons);
        Set<Integer> seen = new HashSet<>();
        List<Integer> toExplore = new ArrayList<>();
        seen.add(0);
        toExplore.add(0);
        while(!toExplore.isEmpty()) {
            int next = toExplore.removeFirst();
            System.out.println("Exploring " + next);
            // Press each button and see if it's a new result
            for (String button : buttons) {
                m.setFromInteger(next);
                m.pressButton(button);
                int result = m.toInteger();
                if (!seen.contains(result)) {
                    seen.add(result);
                    toExplore.add(result);
                }
            }
        }
        System.out.println(seen);
        int sum = seen.stream()
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println("Part2 sum result: " + sum);
    }

    public static void part1(List<String> buttons) {
        FancyMicrowave m = new FancyMicrowave(buttons);
        System.out.println("-----------------");

        Set<Integer> results = new HashSet<>();
        for (int presses = 1; presses <= 3; presses++) {
            for (List<String> combo : sequencesOfLength(presses, buttons)) {
                System.out.println(String.join(" ", combo));
                m.reset();
                m.doOperations(combo);
                int result = m.toInteger();
                System.out.println("Result: " + result);
                results.add(result);
            }
        }
        System.out.println(results);
        int sum = results.stream().reduce(Integer::sum).orElse(0);
        System.out.println("Sum: " + sum);
    }

    private static List<List<String>> sequencesOfLength(int length, List<String> options) {
        if (length == 0) {
            return List.of(List.of()); // empty sequence
        }
        List<List<String>> result = new ArrayList<>();
        for (List<String> shorter: sequencesOfLength(length-1, options)) {
            for (String option: options) {
                List<String> extended = new ArrayList<>(shorter);
                extended.add(option);
                result.add(extended);
            }
        }
        return result;
    }

}
