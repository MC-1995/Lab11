package com.example.lab10.shapes;

import com.example.lab10.geometry2d.*;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapesController {
    @FXML private Canvas canvas;
    @FXML private Pane canvasPane;

    private final List<Shape2D> shapes = new ArrayList<>();
    private final Random random = new Random();
    private Shape2D draggedShape = null;
    private double dragOffsetX, dragOffsetY;

    @FXML
    public void initialize() {
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());
        canvas.widthProperty().addListener((obs, oldV, newV) -> redraw());
        canvas.heightProperty().addListener((obs, oldV, newV) -> redraw());
        canvas.setOnMousePressed(this::onMousePressed);
        canvas.setOnMouseDragged(this::onMouseDragged);
        canvas.setOnMouseReleased(this::onMouseReleased);
    }

    @FXML
    public void addRectangle() {
        double size = 30 + random.nextDouble() * 70;
        double x = random.nextDouble() * Math.max(1, canvas.getWidth() - size);
        double y = random.nextDouble() * Math.max(1, canvas.getHeight() - size);
        shapes.add(new RectangleShape(x, y, size, size, randomColor()));
        redraw();
    }

    @FXML
    public void addCircle() {
        double radius = 15 + random.nextDouble() * 35;
        double x = radius + random.nextDouble() * Math.max(1, canvas.getWidth() - 2 * radius);
        double y = radius + random.nextDouble() * Math.max(1, canvas.getHeight() - 2 * radius);
        shapes.add(new CircleShape(x, y, radius, randomColor()));
        redraw();
    }

    @FXML
    public void addTriangle() {
        double size = 40 + random.nextDouble() * 60;
        double x = size / 2 + random.nextDouble() * Math.max(1, canvas.getWidth() - size);
        double y = size / 2 + random.nextDouble() * Math.max(1, canvas.getHeight() - size);
        shapes.add(new TriangleShape(x, y, size, randomColor()));
        redraw();
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (Shape2D shape : shapes) {
            shape.draw(gc);
        }
    }

    private void onMousePressed(MouseEvent e) {
        double mx = e.getX();
        double my = e.getY();

        if (e.getButton() == MouseButton.SECONDARY) {
            for (int i = shapes.size() - 1; i >= 0; i--) {
                Shape2D shape = shapes.get(i);
                if (shape.contains(mx, my)) {
                    shape.setColor(randomColor());
                    redraw();
                    break;
                }
            }
        } else if (e.getButton() == MouseButton.PRIMARY) {
            for (int i = shapes.size() - 1; i >= 0; i--) {
                Shape2D shape = shapes.get(i);
                if (shape.contains(mx, my)) {
                    draggedShape = shape;
                    shapes.remove(i);
                    shapes.add(shape);
                    dragOffsetX = mx - shape.getX();
                    dragOffsetY = my - shape.getY();
                    redraw();
                    break;
                }
            }
        }
    }

    private void onMouseDragged(MouseEvent e) {
        if (draggedShape != null) {
            draggedShape.setPosition(e.getX() - dragOffsetX, e.getY() - dragOffsetY);
            redraw();
        }
    }

    private void onMouseReleased(MouseEvent e) {
        draggedShape = null;
    }
}