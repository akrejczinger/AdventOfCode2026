package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.List;

public class Day2 {
    // The waypoints appear in a repeating pattern of six colors:
    // red (r), orange (o), yellow (y), green (g), blue (b), and violet (v).
    static final String WAYPOINTS = "roygbv";
    static final Path INPUT_PATH = Path.of("./data/day2.txt");

    public static void main(String[] args) {
        List<String> shortTests = List.of(
            "roygbv",
            "vbgyor",
            "vvvvvv"
        );

        for (String program: shortTests) {
            int index = robotDistance(program);
            System.out.printf("Robot location after program %s is %d\n", program, index);
        }

        List<String> lines = Util.readLines(INPUT_PATH);
        String program = lines.getFirst();
        int index = robotDistance(program);
        System.out.println("Full program result: " + index);

        System.out.println("------------Part 2 -----------------");
        List<String> shortTests2 = List.of(
            "rybryb",
            "vrvbvg",
            "groovyyoyo",
            "roygbvroygbvroygbv"
        );
        for (String prog2: shortTests2) {
            String rearrangedProgram = rearrangeForMaxDistance(prog2);
            int distance = robotDistance(rearrangedProgram);
            System.out.printf("Program %s rearranged is %s , distance: %d\n", prog2, rearrangedProgram, distance);
        }
        System.out.println("---------Part2 final----------------");

        String rearranged = rearrangeForMaxDistance(program);
        int distance = robotDistance(rearranged);
        System.out.printf("Full program rearranged distance: %d\n", distance);
    }

    private static String rearrangeForMaxDistance(String program) {
        // Largest distance is always when the robot jumps to the next identical letter
        // second largest is 1 less and so on, rotated across the waypoints
        // so we have to find all identical letters
        // then rearrange all occurrences at the beginning of the string

        String rotated_waypoints = "rvbgyo";
        StringBuilder resultProgram = new StringBuilder();
        for (char point : rotated_waypoints.toCharArray()) {
            // For each char: check how many times it's included in the string, then put it at the front.
            String withoutChar = program.replace(String.valueOf(point), "");
            int foundCount = program.length() - withoutChar.length();
            resultProgram.repeat(String.valueOf(point), Math.max(0, foundCount));
        }

        return resultProgram.toString();
    }

    private static int robotDistance(String program) {
        int index = 0;
        for (char ch : program.toCharArray()) {
            int oldLocalIndex = index % WAYPOINTS.length();
            int newLocalIndex = WAYPOINTS.indexOf(ch);

            if (newLocalIndex == -1) {
                System.out.println("Invalid jump");
                return -1;
            }

            index = index - oldLocalIndex + newLocalIndex;
            if (newLocalIndex <= oldLocalIndex) {
                // jumping to the next waypoint set
                index += WAYPOINTS.length();
            }
        }
        return index;
    }
}
