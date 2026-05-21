package com.pluralsight.models;

public enum PolygonType {
    TRIANGLE(3),
    SQUARE(4),
    PENTAGON(5),
    HEXAGON(6),
    HEPTAGON(7),
    OCTAGON(8),
    NONAGON(9),
    DECAGON(10);

    public final int sides;

    PolygonType(int sides) {
        this.sides = sides;
    }

    public static PolygonType fromSides(int sides) {
        for (PolygonType type : values()) {
            if (type.sides == sides) {
                return type;
            }
        }
        return null;
    }
}