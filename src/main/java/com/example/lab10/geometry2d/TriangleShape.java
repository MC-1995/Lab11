package com.example.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class TriangleShape extends Shape2D {
    private final double size;

    public TriangleShape(double x, double y, double size, Color color) {
        super(x, y, color);
        this.size = size;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillPolygon(
                new double[]{x, x - size / 2, x + size / 2},
                new double[]{y - size / 2, y + size / 2, y + size / 2},
                3
        );
    }

    @Override
    public boolean contains(double px, double py) {
        Polygon p = new Polygon(
                x, y - size / 2,
                x - size / 2, y + size / 2,
                x + size / 2, y + size / 2
        );
        return p.contains(px, py);
    }
}