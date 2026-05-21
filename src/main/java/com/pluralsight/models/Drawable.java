package com.pluralsight.models;

import com.pluralsight.ui.Turtle;

import java.awt.*;

public abstract class Drawable {
    protected Turtle turtle;
    protected Point location = new Point(0, 0);
    protected Color color = Color.BLACK;
    protected double border = 1.0;

    public void setTurtle(Turtle turtle) {
        this.turtle = turtle;
    }

    public void setLocation(Point location) {
        this.location = location;
    }

    public void setLocationX(int x) {
        this.location.x = x;
    }

    public void setLocationY(int y) {
        this.location.y = y;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setBorder(double border) {
        this.border = border;
    }

    public void paint() {
        turtle.setPenWidth(border);
        turtle.setColor(color);
        turtle.penUp();
        turtle.goTo(location);
        turtle.penDown();
    }
}
