package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Day3 {
    static final Path INPUT_PATH = Path.of("./data/day3.txt");

    private static char[][] toCharGrid(String input) {
        // Transform to a 2D char array
        return input.lines()
            .map(String::toCharArray)
            .toArray(char[][]::new);
    }

    public static void mainSimpleTest(String[] args) {
        List<char[][]> singleSquareTests = List.of(
            toCharGrid("""
            #...#
            .....
            .....
            .....
            #...#
            """),
            toCharGrid("""
            #...#
            .....
            .....
            .....
            #...#
            """),
            toCharGrid("""
            .#..#
            .....
            .....
            .#..#
            .....
            """),
            toCharGrid("""
            .....
            .....
            .##..
            .##..
            .....
            """),
            toCharGrid("""
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """)
        );

        List<char[][]> twoSquareTests = List.of(
            toCharGrid("""
            #..#
            .##.
            .##.
            #..#
            """),

            toCharGrid("""
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """),

            toCharGrid("""
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """),

            toCharGrid("""
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """)
        );

//        for (char[][] grid : twoSquareTests) {
//            int count = squareCount(grid);
//            System.out.println(gridToString(grid));
//            System.out.println("Square count: " + count);
//            System.out.println("--------------------------------------");
//        }

        char[][] fiveSquareTest = toCharGrid("""
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """);

        int count = squareCount(fiveSquareTest);
        System.out.println("Five square test count: " + count);

        char[][] thirtySquareTest = toCharGrid("""
        #####
        #####
        #####
        #####
        #####
        """);

        count = squareCount(thirtySquareTest);
        System.out.println("Thirty square test count: " + count);
    }

    public static void main(String[] args) {
        List<String> lines = Util.readLines(INPUT_PATH);
        String input = String.join("\n", lines);
        char[][] grid = toCharGrid(input);
        System.out.println(Arrays.toString(grid[0]));
        int count = squareCount(grid);
        System.out.println("Full test count: " + count);
    }

    public static String gridToString(char[][] grid) {
        StringBuilder result = new StringBuilder();
        for (char[] row : grid) {
            result.append(Arrays.toString(row));
            result.append('\n');
        }
        return result.toString();
    }

    public static boolean hasSquare(char[][] grid, int row, int col, int size) {
        // Check a single square in the grid
        int endRow = row + size;
        int endCol = col + size;
        if (size <= 0 || endRow >= grid.length || endCol >= grid[0].length) {
            // Outside array or zero-size square
            return false;
        }

        return (grid[row][col] == '#' && grid[endRow][col] == '#' && grid[row][endCol] == '#' && grid[endRow][endCol] == '#');
    }

    public static int squareCount(char[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            // empty grid
            return 0;
        }

        int result = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                int maxSize = Math.min(grid.length - row - 1, grid[0].length - col - 1);
                for (int size=1; size <= maxSize; size++) {
                    if (hasSquare(grid, row, col, size)) {
                        result++;
                    }
                }
            }
        }
        return result;
    }
}
