package com.example.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class CircleShape extends Shape2D {
    private final double radius;

    public CircleShape(double x, double y, double radius, Color color) {
        super(x, y, color);
        this.radius = radius;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);
    }

    @Override
    public boolean contains(double px, double py) {
        return Math.pow(px - x, 2) + Math.pow(py - y, 2) <= radius * radius;
    }
}