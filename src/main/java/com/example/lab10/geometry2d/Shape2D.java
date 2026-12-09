package com.example.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Shape2D {
    protected double x, y;
    protected Color color;

    public Shape2D(double x, double y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public abstract void draw(GraphicsContext gc);
    public abstract boolean contains(double px, double py);

    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public Color getColor() { return color; }
    public void setColor(Color color) { this.color = color; }
}