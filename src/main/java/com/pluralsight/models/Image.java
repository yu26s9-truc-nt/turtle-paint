package com.pluralsight.models;

import com.pluralsight.ui.Turtle;

import java.awt.geom.Point2D;
import java.io.File;

public class Image extends Drawable {
    protected File file = null;
    protected double size = 0;

    public Image() {}

    public Image(Turtle turtle, String[] parts) {
        this(
                turtle,
                new Point2D.Double(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])),
                new File(parts[5]),
                Double.parseDouble(parts[6])
        );
    }

    public Image(Turtle turtle, Point2D location, File file, double size) {
        this.turtle = turtle;
        this.location = location;
        this.file = file;
        this.size = size;
    }

    @Override
    public void paint() {
        super.paint();
        turtle.setHeading(turtle.getHeading() - 90);
        if (size == 0) turtle.drop(file.getName());
        else turtle.drop(file.getName(), size);
    }

    @Override
    public String toFileFormat() {
        return String.format(
                "image|%s|%s|%.2f",
                super.toFileFormat(),
                file.getName(),
                size
        );
    }
}
