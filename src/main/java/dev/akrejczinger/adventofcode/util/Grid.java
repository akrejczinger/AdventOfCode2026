package dev.akrejczinger.adventofcode.util;

import java.util.*;

/** Bidirectional mapping between coordinates and integer nodes. */
public class Grid {
    private final Map<Vec2, Integer> nodeByPoint;
    private final Map<Integer, Vec2> pointByNode;
    private final int gridSize; // square grids only

    public Grid(int gridSize) {
        this.gridSize = gridSize;
        this.nodeByPoint = new HashMap<>();
        this.pointByNode = new HashMap<>();
    }

    // Alignment of the grid is not guaranteed!
    // First corner in edges will be the origin, coords growing right and down
    public Grid(MultiMap map, int gridSize, List<Integer> topEdge) {
        this(gridSize);

        // Grid generation line by line
        int x = 0;
        int y = 0;
        List<Integer> currentLine = topEdge;
        List<Integer> nextLine = new ArrayList<>();
        boolean finished = false;
        while (!finished) {
            for (Integer node : currentLine) {
                this.put(x, y, node);
                // Copy: map.get() returns the map's own list, and we remove from it below
                List<Integer> connections = new ArrayList<>(map.get(node));
                // Remove already visited nodes and current line nodes
                connections.removeAll(currentLine);
                connections.removeAll(this.pointByNode.keySet());
                // We should get only 0 or 1 connections. 0 means we're done.
                if (connections.isEmpty()) {
                    finished = true;
                } else if (connections.size() == 1) {
                    nextLine.add(connections.getFirst());
                } else {
                    throw new IllegalStateException("Unexpected connections of node " + node + ": " + connections);
                }
                x++;
            }

            // Line break
            currentLine = new ArrayList<>(nextLine);
            nextLine.clear();
            x = 0;
            y++;
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int y = 0; y < this.gridSize; y++) {
            for (int x = 0; x < this.gridSize; x++) {
                int node = this.get(x, y);
                if (x < this.gridSize - 1) {
                    builder.append("%04d--".formatted(node));
                } else {
                    builder.append("%04d".formatted(node));
                }
            }
            builder.append("\n");
            if (y < this.gridSize - 1) {
                // Padding line with connection lines
                for (int x = 0; x < this.gridSize; x++) {
                    if (x == 0) {
                        builder.append("  |  ");
                    } else {
                        builder.append("   |  ");
                    }
                }
                builder.append("\n");
            }
        }
        return builder.toString();
    }

    public void put(int x, int y, int node, boolean force) {
        Vec2 point = new Vec2(x, y);
        put(point, node, force);
    }

    public void put(int x, int y, int node) {
        Vec2 point = new Vec2(x, y);
        put(point, node, false);
    }

    public void put(Vec2 vec2, int node) {
        put(vec2, node, false);
    }

    /** Places a node. Throws if the node or the coordinates are already in use, unless force=true. */
    public void put(Vec2 vec2, int node, boolean force) {
        if (nodeByPoint.containsKey(vec2) || pointByNode.containsKey(node)) {
            if (!force) {
                throw new IllegalArgumentException(
                    "Already placed: node " + node + " or point " + vec2);
            }
        }
        nodeByPoint.put(vec2, node);
        pointByNode.put(node, vec2);
    }

    /** Returns null if there is no node at these coordinates. */
    public Integer get(int x, int y) {
        return nodeByPoint.get(new Vec2(x, y));
    }

    /** Returns null if the node has not been placed. */
    public Vec2 getCoordinates(int node) {
        return pointByNode.get(node);
    }

    public Map<Vec2, Integer> getNodeByPoint() {
        return nodeByPoint;
    }

    public int getGridSize() {
        return gridSize;
    }

    public Map<Integer, Vec2> getPointByNode() {
        return pointByNode;
    }
}
