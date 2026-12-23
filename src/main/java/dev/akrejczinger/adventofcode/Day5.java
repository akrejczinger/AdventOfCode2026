package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.FancyMicrowave;
import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Day5 {
    static final Path INPUT_PATH = Path.of("./data/day5.txt");

    public static void main(String[] args) {
//        List<String> lines = Util.readLines(INPUT_PATH);
        List<String> lines = List.of("[9] [*9] [/2] [1->9] [oct] [bksp]");

        List<String> buttons = List.of(lines.getFirst().split(" "));
        FancyMicrowave m = new FancyMicrowave(buttons);
        System.out.println("-----------------");

        Set<Integer> results = new HashSet<>();
        // TODO FIXME two-button and one-button presses should also be included!
        for (List<String> combo : cartesianProduct3(buttons)) {
            System.out.println(String.join(" ", combo));
            m.reset();
            m.doOperations(combo);
            int result = m.toInteger();
            System.out.println("Result: " + result);
            results.add(result);
        }
        System.out.println(results);
        int sum = results.stream().reduce(Integer::sum).orElse(0);
        System.out.println("Sum: " + sum);
    }

    private static List<List<String>> cartesianProduct3(List<String> input) {
        List<List<String>> result = new ArrayList<>();
        // Triple loop iterating over the list
        for (String pick1 : input) {
            for (String pick2: input) {
                for (String pick3: input) {
                    result.add(List.of(pick1, pick2, pick3));
                }
            }
        }
        return result;
    }
}
