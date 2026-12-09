package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.Util;

import java.math.BigInteger;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;


public class Day3 {
    private record Vec2(int x, int y){}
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
//        char[][] sixSquareTest = toCharGrid("""
//        #.#.#
//        .....
//        #.#.#
//        .....
//        #.#.#
//        """);
//        char[][] oneNinetySixSquares = toCharGrid("""
//        #######
//        #######
//        #######
//        #######
//        #######
//        #######
//        #######
//        """);
        char[][] grid = toCharGrid(input);
        int count = rotatedSquareCount(grid);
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
        // Loop through starting locations
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                // Check if any dimension is out of bounds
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

    private static char safeGet(char[][] grid, Vec2 position, char defaultChar) {
        if (position.x() < 0 || position.x() >= grid[0].length || position.y() < 0 || position.y() >= grid.length) {
            return defaultChar;
        }
        return grid[position.y()][position.x()];
    }

    // Check if a square exists based on the "top left" and "top right" (possibly rotated) corners
    // We assume that both of topRight's coordinates are bigger than topLeft's
    private static boolean hasRotatedSquare(char[][] grid, Vec2 topLeft, Vec2 topRight) {
        // (dx, dy)
        Vec2 direction = new Vec2(topRight.x() - topLeft.x(), topRight.y() - topLeft.y());
        // 90 degree rotation: (-dy, dx)
        Vec2 rotatedDirection = new Vec2(-1 * direction.y(), direction.x());

        Vec2 bottomLeft = new Vec2(topLeft.x() + rotatedDirection.x(), topLeft.y() + rotatedDirection.y());
        Vec2 bottomRight = new Vec2(topRight.x() + rotatedDirection.x(), topRight.y() + rotatedDirection.y());

        char bottomLeftChar = safeGet(grid, bottomLeft, '?');
        char bottomRightChar = safeGet(grid, bottomRight, '?');

        return (bottomLeftChar == '#' && bottomRightChar == '#');
    }

    public static int rotatedSquareCount(char[][] grid) {
        // Turn the grid into a sparse grid.
        Set<Vec2> sparseGrid = new HashSet<>();
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == '#') {
                    sparseGrid.add(new Vec2(row, col));
                }
            }
        }
        // List of the same grid, for iteration
        List<Vec2> sparseList = new ArrayList<>(sparseGrid);

        // Iterate over all pairs of found hash coordinates
        // This gives me a direction B - A. Then rotate it 90 degrees and get potential corners C, D.
        int squareCount = 0;
        for (int i = 0; i < sparseList.size(); i++) {
            Vec2 a = sparseList.get(i);
            for (int j = 0; j < i; j++) {
                Vec2 b = sparseList.get(j);
                Vec2 diff = new Vec2(b.x() - a.x(), b.y() - a.y());
                // 90 degree rotation: (-dy, dx)
                Vec2 rotDiff = new Vec2(-1 * diff.y(), diff.x());

                Vec2 c = new Vec2(a.x() + rotDiff.x(), a.y() + rotDiff.y());
                Vec2 d = new Vec2(b.x() + rotDiff.x(), b.y() + rotDiff.y());
                if (sparseGrid.containsAll(List.of(c, d))) {
                    System.out.println("Found square, corners coords:");
                    System.out.println(a);
                    System.out.println(b);
                    System.out.println(c);
                    System.out.println(d);
                    squareCount++;
                }
                // Also check reverse direction
                Vec2 c2 = new Vec2(a.x() - rotDiff.x(), a.y() - rotDiff.y());
                Vec2 d2 = new Vec2(b.x() - rotDiff.x(), b.y() - rotDiff.y());
                if (sparseGrid.containsAll(List.of(c2, d2))) {
                    System.out.println("Found square, corners coords:");
                    System.out.println(a);
                    System.out.println(b);
                    System.out.println(c2);
                    System.out.println(d2);
                    squareCount++;
                }
            }
        }

        // Every square found 4 times (found by all 4 sides)
        return squareCount / 4;
    }
}
