package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class Day4 {
    static final Path INPUT_PATH = Path.of("./data/day4.txt");

    public static void main(String[] args) {
        List<String> lines = Util.readLines(INPUT_PATH);
        int result = lines.stream()
            .map(Day4::findShiftedMatchLength)
            .reduce(0, Integer::sum);
        System.out.println(result);

        String joinedLine = String.join("", lines);
        int result2 = findShiftedMatchLength(joinedLine);
        System.out.println("Day2 result: " + result2);

//        // Testing
//        List<String> inputs = List.of(
//            "rgbrgbrgbr",
//            "?rv",
//            "o??v???y", // match: o*yv*
//            "??bg?v??",
//            "??b?????",
//            "???"
//        );
//        for (String pattern : inputs) {
//            System.out.println("-------------------");
//            System.out.println(pattern);
//            int length = findShiftedMatchLength(pattern);
//            System.out.println("Found length: " + length);
//        }
    }

    private static int findShiftedMatchLength(String pattern) {
        // Shift all questionmarks to the end
        // Remove wildcards from the beginning
        String firstWildcardsStripped = pattern.replaceFirst("^\\?+", "");
        int shift = pattern.length() - firstWildcardsStripped.length();

        // Last few items should be filled with nulls - replace with questionmakrs
        char[] shiftPattern = Arrays.copyOf(firstWildcardsStripped.toCharArray(), pattern.length());
        for (int i = firstWildcardsStripped.length(); i < shiftPattern.length; i++) {
            shiftPattern[i] = '?';
        }

        return findMatchLength(shiftPattern);
    }

    private static int findMatchLength(String pattern) {
        return findMatchLength(pattern.toCharArray());
    }

    private static int findMatchLength(char[] pattern) {
        for (int matchLength = 1; matchLength < pattern.length; matchLength++) {
            if (matchPossible(pattern, matchLength)) {
                return matchLength;
            }
        }
        return pattern.length;
    }

    private static boolean matchPossible(char[] pattern, int matchLength) {
        for (int i = 0; i < pattern.length; i++) {
            if (pattern[i] == '?') {
                continue; // no need to check matches
            }
            // check that repeated letters either overlap with '?' or itself only
            for (int j = i; j < pattern.length; j += matchLength) {
                if (pattern[j] != '?' && pattern[i] != pattern[j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
