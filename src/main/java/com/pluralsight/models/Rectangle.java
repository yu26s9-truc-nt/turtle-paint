package com.pluralsight.models;

public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void paint() {
        super.paint();
        turtle.setHeading(90);

        for (int i = 0; i < 4; ++i) {
            if (i % 2 == 0) turtle.forward(height);
            else turtle.forward(width);
            turtle.turnRight(90);
        }
    }
}
