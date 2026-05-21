package com.pluralsight.models;

import com.pluralsight.ui.Turtle;

import java.awt.Point;
import java.awt.Color;

public class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public Circle(Turtle turtle, String[] parts) {
        int x = Integer.parseInt(parts[1]);
        int y = Integer.parseInt(parts[2]);
        double border = Double.parseDouble(parts[3]);


    }

    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void paint() {
        double C = calculateCircumference();
        super.paint();
        turtle.setHeading(90);

        for (int i = 0; i < 360; ++i) {
            turtle.forward(C / 360);
            turtle.turnRight(1);
        }
    }
}
