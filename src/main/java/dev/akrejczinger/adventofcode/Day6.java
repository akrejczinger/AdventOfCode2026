package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.MultiMap;
import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.*;

public class Day6 {
    static final Path INPUT_PATH = Path.of("./data/day6_small.txt");
//    static final Path INPUT_PATH = Path.of("./data/day6.txt");

    public static void main(String[] args) {
        List<String> lines = Util.readLines(INPUT_PATH);
        MultiMap map = readMap(lines);
        System.out.println(map);

        List<Integer> corners = findCorners(map);
        List<Integer> edges = findEdges(map);
        System.out.println("corners: " + corners);
        System.out.println("edges: " + edges);

        List<List<Integer>> edgesWalked = findEdgeLines(map, corners, edges);
        System.out.println(edgesWalked);
    }

    public static boolean isInListOfLists(List<List<Integer>> multiList, int item) {
        return multiList.stream().anyMatch(inner -> inner.contains(item));
    }

    public static List<Integer> walkEdge(
            MultiMap map, List<Integer> corners, List<Integer> edges,
            int startCorner, int startEdge) {
        // Walk on an edge, only via edge nodes, until a corner is reached
        // startEdge is only used to identify which edge to pick from the corner
        int current = startCorner;
        int next;
        boolean isCornerReached = false;
        List<Integer> result = new ArrayList<>();
        while (!isCornerReached) {
            result.add(current);
            if (current == startCorner) {
                next = startEdge;
            } else {
                List<Integer> options = map.get(current);
                List<Integer> maybeCorner = options.stream()
                    .filter(node -> !result.contains(node))
                    .filter(corners::contains).toList();
                List<Integer> maybeEdge = options.stream()
                    .filter(node -> !result.contains(node))
                    .filter(edges::contains)
                    .toList();
                if (maybeCorner.size() == 1) {
                    next = maybeCorner.getFirst();
                    result.add(next);
                    isCornerReached = true;
                } else if (maybeEdge.size() == 1) {
                    next = maybeEdge.getFirst();
                } else {
                    // should be impossible
                    System.out.println("ERROR: unexpected state, corners: " + maybeCorner + " edges: " + maybeEdge);
                    return List.of();
                }
            }
            current = next;
            // if we are at startCorner: startEdge is next
            // otherwise: there should be a single connected edge node
        }
        return result;
    }

    public static List<List<Integer>> findEdgeLines(MultiMap map, List<Integer> corners, List<Integer> edges) {
        // Organize the edges list into lines with the corners included (and duplicated)
        List<List<Integer>> result = new ArrayList<>();
        for (Integer corner : corners) {
            List<Integer> connections = map.get(corner);
            for (Integer node : connections) {
                if (!isInListOfLists(result, node)) {
                    List<Integer> edge = walkEdge(map, corners, edges, corner, node);
                    result.add(edge);
                }
            }
        }
        return result;
    }

    public static List<Integer> findCorners(MultiMap map) {
        return findConnectionCount(map, 2);
    }

    public static List<Integer> findEdges(MultiMap map) {
        return findConnectionCount(map, 3);
    }

    public static List<Integer> findConnectionCount(MultiMap map, int connectionCount) {
        List<Integer> result = new ArrayList<>();
        for (Map.Entry<Integer, List<Integer>> entry : map.hashmap().entrySet()) {
            List<Integer> connections = entry.getValue();
            if (connections.size() == connectionCount) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static MultiMap readMap(List<String> lines) {
        MultiMap map = new MultiMap();
        for (String line : lines) {
            String[] parts = line.split("-");
            String rest = parts[1];
            int currentNode = Integer.parseInt(parts[0]);
            String[] restSplit = rest.split(",");
            for (String s : restSplit) {
                int number = Integer.parseInt(s);
                map.add(currentNode, number);
            }
        }
        return map;
    }
}
