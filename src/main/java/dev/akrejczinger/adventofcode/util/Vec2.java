package dev.akrejczinger.adventofcode.util;

public record Vec2(int x, int y) {
    public Vec2 add(Vec2 other) {
        return new Vec2(x + other.x, y + other.y);
    }

    public Vec2 subtract(Vec2 other) {
        return new Vec2(x - other.x, y - other.y);
    }

    /** Rotates by 90 degrees around the origin: clockwise when y grows downwards, as in Grid. */
    public Vec2 rotate90() {
        return new Vec2(-y, x);
    }

    /** Inverse of rotate90. */
    public Vec2 reverseRotate90() {
        return new Vec2(y, -x);
    }

    /** Negates x (mirrors left-right). */
    public Vec2 flipX() {
        return new Vec2(-x, y);
    }

    /** Negates y (mirrors top-bottom). */
    public Vec2 flipY() {
        return new Vec2(x, -y);
    }
}
