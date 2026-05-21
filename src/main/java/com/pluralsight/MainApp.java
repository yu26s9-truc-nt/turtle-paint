package com.pluralsight;

import com.pluralsight.models.*;
import com.pluralsight.ui.Console;
import com.pluralsight.ui.Turtle;
import com.pluralsight.ui.World;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class MainApp {
    private static World world;
    private static Turtle turtle;

    public static void displayHomeScreen() {
        Map<String, Runnable> options = new LinkedHashMap<>();
        options.put("Add shape", MainApp::processAddShapeRequest);
        options.put("Draw Image", MainApp::processDrawImageRequest);
        options.put("Save Image", MainApp::processSaveImageRequest);
        options.put("Save Painting", MainApp::processSavePaintingRequest);
        options.put("Open Painting", MainApp::processOpenPaintingRequest);
        options.put("Clear", () -> world.erase());
        options.put("Exit", () -> System.out.println("Good bye!!!"));

        String[] labels = options.keySet().toArray(String[]::new);

        while (true) {
            System.out.println("====Home screen====");
            int option = Console.promptForIndexOptions("Please choose option: ", labels);
            options.get(labels[option - 1]).run();
            if (option == labels.length) {
                return;
            }
        }
    }

    public static void processAddShapeRequest() {
        Map<String, Supplier<Drawable>> options = new LinkedHashMap<>();

        options.put("Circle", MainApp::processAddCircleRequest);
        options.put("Regular Polygon", MainApp::processAddRegularPolygonRequest);
        //options.put("Irregular Polygon", MainApp::processAddIrregularPolygonRequest);
        options.put("Back", () -> null);

        String[] labels = options.keySet().toArray(String[]::new);

        while (true) {
            System.out.println("====Shape====");

            int option = Console.promptForIndexOptions("Choose option: ", labels);
            if (option == labels.length) {
                break;
            }

            Drawable drawable = options.get(labels[option - 1]).get();

            Integer x = Console.promptForInt("Enter x (leave blank for default of 0): ", true);
            Integer y = Console.promptForInt("Enter y (leave blank for default of 0): ", true);
            Double border = Console.promptForDouble("Enter border (leave blank for default of 1.0): ", true);
            String colorInput = Console.promptForString("Enter color (leave blank for default of black): ");
            Color color = null;
            try {
                color = (Color) Color.class.getField(colorInput).get(null);
            } catch (Exception ignored) {};

            drawable.setTurtle(turtle);
            if (x != null) drawable.setLocationX(x);
            if (y != null) drawable.setLocationY(y);
            if (color != null) drawable.setColor(color);
            if (border != null) drawable.setBorder(border);
            drawable.paint();
        }
    }

    public static Drawable processAddCircleRequest() {
        double radius = Console.promptForDouble("Enter the radius: ");

        return new Circle(radius);
    }

    public static Drawable processAddRegularPolygonRequest() {
        String[] names = Stream.concat(
                Arrays.stream(PolygonType.values()).map(Enum::name),
                Stream.of("CUSTOM")
        ).toArray(String[]::new);

        int option = Console.promptForIndexOptions("Please choose option: ", names);
        int sides = 0;
        if (option == names.length) {
            sides = Console.promptForInt("Enter the sides: ");
        } else {
            sides = option + 2;
        }
        double length = Console.promptForDouble("Enter the length: ");
        return new RegularPolygon(sides, length);
    }

    public static void processDrawImageRequest() {

    }

    public static void processSaveImageRequest() {

    }

    public static void processSavePaintingRequest() {

    }

    public static void processOpenPaintingRequest() {}

    public static void main(String[] args) {
        int width = Console.promptForInt("Enter canvas width: ");
        int height = Console.promptForInt("Enter canvas height: ");
        world = new World(width, height);
        turtle = new Turtle(world);
        displayHomeScreen();

        /*try {
            // This starter code to get you familiar with how
            // the TurtleLogo application works

            // The world is your canvas

            BufferedImage img = ImageIO.read(new File("test3.jpg"));

            int width = img.getWidth();
            int height = img.getHeight();

            World world = promptForWorldCanvas();
            Turtle turtle = new Turtle(world);
            //turtle.setPenWidth(2);
            //turtle.setColor(Color.GREEN);

            int threshold = 120;

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    Color c = new Color(img.getRGB(x, y));
                    int brightness = (c.getRed() + c.getGreen() + c.getBlue()) / 3;
                    if (brightness > threshold) continue; // skip white

                    // Find how far this color span extends
                    int spanEnd = x;
                    while (spanEnd < width) {
                        Color next = new Color(img.getRGB(spanEnd, y));
                        int b = (next.getRed() + next.getGreen() + next.getBlue()) / 3;
                        if (b > threshold) break;
                        //if (!next.equals(c)) break;
                        spanEnd++;
                    }
                    System.out.printf("%d, %d\n", x, y);
                    // Draw the whole span in one move
                    turtle.penUp();
                    turtle.goTo(x - width / 2, height / 2 - y);
                    turtle.setColor(c);
                    turtle.penDown();
                    turtle.forward(spanEnd - x + 1);

                    x = spanEnd; // jump x forward
                }
            }

            turtle.penUp();
            turtle.setHeading(turtle.getHeading() - 90);
            //t.goTo(100, 50);

            turtle.drop("test.jpeg", 1000);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }*/
    }
}
