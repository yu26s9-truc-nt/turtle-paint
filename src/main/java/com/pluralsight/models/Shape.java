package com.pluralsight.models;

import java.awt.Color;
import java.awt.Point;

import com.pluralsight.ui.Turtle;

public abstract class Shape extends Drawable {
    public Shape() {

    }

    public Shape(Turtle turtle, Point location, Color color, double border) {
        this.turtle = turtle;
        this.location = location;
        this.color = color;
        this.border = border;
    }

    @Override
    public void paint() {
        super.paint();
        turtle.setColor(color);
    }
}
