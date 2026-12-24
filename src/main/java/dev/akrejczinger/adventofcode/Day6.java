package dev.akrejczinger.adventofcode;

import dev.akrejczinger.adventofcode.util.MultiMap;
import dev.akrejczinger.adventofcode.util.Util;

import java.nio.file.Path;
import java.util.*;

public class Day6 {
//    static final Path INPUT_PATH = Path.of("./data/day6_small.txt");
//    static final Path INPUT_PATH = Path.of("./data/day6_5by5.txt");
    static final Path INPUT_PATH = Path.of("./data/day6.txt");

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

        List<Integer> midPoints = getEdgeMidpoints(edgesWalked);
        System.out.println("Midpoints: " + midPoints);

        int gridSize = edgesWalked.getFirst().size();
        int result = getGridMidpoint(map, midPoints, gridSize);
        System.out.println("Result: " + result);
    }

    public static boolean isInListOfLists(List<List<Integer>> multiList, int item) {
        return multiList.stream().anyMatch(inner -> inner.contains(item));
    }

    public static int getGridMidpoint(MultiMap map, List<Integer> midPoints, int gridSize) {
        // Get all points which are size / 2 away from the edge midpoints
        // do this from all edge midpoints, they will only intersect in the grid middle
        int jumpsNeeded = gridSize / 2;
        Set<Integer> candidates = new HashSet<>(map.hashmap().keySet());
        for (Integer midPoint : midPoints) {
            Set<Integer> fromPoint = getNumberOfJumpsAway(map, midPoint, jumpsNeeded);
            candidates.retainAll(fromPoint);
        }
        assert candidates.size() == 1;
        return candidates.stream().findFirst().orElse(-1);
    }

    private static Set<Integer> getNumberOfJumpsAway(MultiMap map, int startNode, int jumps) {
        // Get a set of nodes N jumps away from a certain node
        Set<Integer> visited = new HashSet<>(List.of(startNode));
        Set<Integer> toExplore = new HashSet<>(List.of(startNode));
        for (int i = 0; i < jumps; i++) {
            // get next nodes from current set
            Set<Integer> checkNext = new HashSet<>();
            for (Integer node : toExplore) {
                visited.add(node);
                Set<Integer> options = new HashSet<>(map.get(node));
                checkNext.addAll(options);
                checkNext.removeAll(visited);
            }
            toExplore = checkNext;
        }
        return toExplore;
    }

    public static List<Integer> getEdgeMidpoints(List<List<Integer>> edges) {
        int size = edges.get(0).size();
        int midpointIdx = size / 2;
        List<Integer> result = new ArrayList<>();
        for (List<Integer> edge : edges) {
            result.add(edge.get(midpointIdx));
        }
        return result;
    }

    public static List<Integer> walkEdge(
            MultiMap map, List<Integer> corners, List<Integer> edges,
            int startCorner, int startEdge) {
        // Walk on an edge, only via edge nodes, until a corner is reached
        // startEdge is only used to identify which edge to pick from the corner
        List<Integer> result = new ArrayList<>();
        result.add(startCorner);
        int current = startEdge;
        while (!corners.contains(current)) {
            result.add(current);
            // there should be a single unvisited edge or corner node connected
            current = map.get(current).stream()
                .filter(node -> !result.contains(node))
                .filter(node -> edges.contains(node) || corners.contains(node))
                .findFirst()
                .orElseThrow();
        }
        result.add(current);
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
