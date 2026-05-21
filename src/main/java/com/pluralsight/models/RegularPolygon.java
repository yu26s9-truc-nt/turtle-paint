package com.pluralsight.models;

import com.pluralsight.ui.Turtle;

import java.awt.*;

public class RegularPolygon extends Shape {
    private final int sides;
    private final double length;

    public RegularPolygon(int sides, double length) {
        this.sides = sides;
        this.length = length;
    }

    public RegularPolygon(Turtle turtle, Point location, Color color, int border, int sides, double length) {
        super(turtle, location, color, border);

        this.sides = sides;
        this.length = length;
    }

    public double calculateInteriorAngel() {
        return ((sides - 2) * 180.0) / sides;
    }

    public double calculateExteriorAngle() {
        return 360.0 / sides;
    }

    @Override
    public void paint() {
        super.paint();
        double exteriorAngle = calculateExteriorAngle();

        for (int i = 0; i < sides; ++i) {
            turtle.forward(length);
            turtle.turnRight(exteriorAngle);
        }
    }
}
