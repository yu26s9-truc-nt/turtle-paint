package com.pluralsight.models;

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

import com.pluralsight.ui.Turtle;

public class DrawingImage extends Image {

    public DrawingImage(Turtle turtle, Point2D location, Color color, double border, File file, double size) {
        this.turtle = turtle;
        this.location = location;
        this.color = color;
        this.border = border;
        this.file = file;
        this.size = size;
    }

    public DrawingImage(Turtle turtle, String[] parts) {
        this(
                turtle,
                new Point2D.Double(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])),
                Drawable.calculateColor(parts[3]),
                Double.parseDouble(parts[4]),
                new File(parts[5]),
                Double.parseDouble(parts[6])
        );
    }

    @Override
    public void paint() {
        turtle.setPenWidth(border);
        turtle.setColor(color);
        turtle.penUp();
        turtle.goTo(location);
        turtle.penDown();

        try {
            BufferedImage img = ImageIO.read(file);

            int width = img.getWidth();
            int height = img.getHeight();
            double scale = size / width;
            //double scale = Math.min((double) targetWidth / width, (double) targetHeight / height);
            int threshold = 120;

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    Color c = new Color(img.getRGB(x, y));
                    int brightness = (c.getRed() + c.getGreen() + c.getBlue()) / 3;
                    if (brightness > threshold) continue; // skip white/light pixels

                    // Find how far this color span extends
                    int spanEnd = x;
                    while (spanEnd < width) {
                        Color next = new Color(img.getRGB(spanEnd, y));
                        int b = (next.getRed() + next.getGreen() + next.getBlue()) / 3;
                        if (b > threshold) break;
                        spanEnd++;
                    }

                    // Draw the whole span in one move
                    turtle.penUp();
                    //turtle.goTo((x - (double) width / 2) * scale, ((double) height / 2 - y) * scale);
                    //turtle.setColor(c);
                    //turtle.goTo(location.getX() + x * scale, location.getY() - y * scale);
                    double startX = location.getX() - (width * scale) / 2;
                    double startY = location.getY() + (height * scale) / 2;

                    turtle.goTo(startX + x * scale, startY - y * scale);
                    turtle.penDown();
                    turtle.forward((spanEnd - x + 1) * scale);

                    x = spanEnd; // jump x forward
                }}
            } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String toFileFormat() {
        String s = super.toFileFormat();
        return "drawing-" + s;
    }
}
