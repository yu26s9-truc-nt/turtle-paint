package com.pluralsight.ui;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.pluralsight.MainApp;
import com.pluralsight.models.Drawable;

public class Painting {
    private World world;
    private Turtle turtle;
    private Color backgroundColor;
    private ArrayList<Drawable> drawables = new ArrayList<>();

    public Painting(World world, Turtle turtle, Color backgroundColor) {
        this.world = world;
        this.turtle = turtle;
        this.backgroundColor = backgroundColor;
    }

    public World getWorld() {
        return world;
    }

    public Turtle getTurtle() {
        return turtle;
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public List<Drawable> getDrawables() {
        return drawables;
    }

    public void addDrawable(Drawable drawable) {
        drawables.add(drawable);
    }

    public void clear() {
        world.erase();
    }
}
