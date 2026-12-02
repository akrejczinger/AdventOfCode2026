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
