package edu.haramaya.cosc3053.day_37;

import javafx.fxml.FXML;
import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.WritableImage;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Day37Controller {

    // two points of the picture that we check later
    private static final int SUN_X = 410;
    private static final int SUN_Y = 70;
    private static final int WALL_X = 115;
    private static final int WALL_Y = 170;

    // controls from the FXML (names must match the fx:id values)
    @FXML private Canvas canvas;
    @FXML private Label statusLabel;

    private GraphicsContext gc;

    @FXML
    private void initialize() {
        // 37.1: get the pen and brush from the canvas
        gc = canvas.getGraphicsContext2D();
        drawScene();

        // 37.3: confirm the starting state
        System.out.println("Canvas size: " + canvas.getWidth() + " x " + canvas.getHeight());
    }

    // 37.2: paint the whole picture; later shapes cover earlier ones
    private void drawScene() {
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        // sky and ground
        gc.setFill(Color.web("#BBDEFB"));
        gc.fillRect(0, 0, w, h);
        gc.setFill(Color.web("#A5D6A7"));
        gc.fillRect(0, 240, w, 60);

        // sun: an oval inside a 60 x 60 box is a circle (center = 410, 70)
        gc.setFill(Color.web("#FFD54F"));
        gc.fillOval(380, 40, 60, 60);

        // house wall: filled, then outlined
        gc.setFill(Color.web("#EF5350"));
        gc.fillRect(100, 160, 120, 80);
        gc.setStroke(Color.web("#B71C1C"));
        gc.setLineWidth(2);
        gc.strokeRect(100, 160, 120, 80);

        // roof: a polygon from two arrays (Day 3): x values and y values of 3 corners
        gc.setFill(Color.web("#5D4037"));
        gc.fillPolygon(new double[]{90, 160, 230}, new double[]{160, 100, 160}, 3);

        // door
        gc.setFill(Color.web("#3E2723"));
        gc.fillRect(145, 195, 30, 45);

        // horizon line
        gc.setStroke(Color.web("#2E7D32"));
        gc.setLineWidth(3);
        gc.strokeLine(0, 240, w, 240);

        // text
        gc.setFill(Color.web("#1A237E"));
        gc.setFont(Font.font("System", FontWeight.BOLD, 20));
        gc.fillText("Day 37: Canvas Drawing", 20, 30);
    }

    // 37.2: draw a dot where the user clicks (x and y are inside the canvas)
    @FXML
    private void onCanvasClick(MouseEvent event) {
        gc.setFill(Color.web("#6A1B9A"));
        gc.fillOval(event.getX() - 5, event.getY() - 5, 10, 10);
        report("Dot at (" + (int) event.getX() + ", " + (int) event.getY() + ")");
    }

    @FXML
    private void onDraw() {
        drawScene();
        report("Scene drawn");
    }

    @FXML
    private void onClear() {
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        report("Canvas cleared");
    }

    // 37.3: take a picture of the canvas and read two pixels
    @FXML
    private void onCheck() {
        SnapshotParameters params = new SnapshotParameters();
        params.setFill(Color.TRANSPARENT);          // without this, empty areas look white
        WritableImage image = canvas.snapshot(params, null);

        System.out.println("Sun pixel (" + SUN_X + ", " + SUN_Y + "): "
                + describe(image.getPixelReader().getColor(SUN_X, SUN_Y)));
        System.out.println("Wall pixel (" + WALL_X + ", " + WALL_Y + "): "
                + describe(image.getPixelReader().getColor(WALL_X, WALL_Y)));
        statusLabel.setText("Pixels checked (see the console)");
    }

    // turns a Color into readable text, or "empty" if it is fully transparent
    private String describe(Color color) {
        if (color.getOpacity() == 0.0) {
            return "empty";
        }
        return String.format("rgb(%d, %d, %d)",
                Math.round(color.getRed() * 255),
                Math.round(color.getGreen() * 255),
                Math.round(color.getBlue() * 255));
    }

    private void report(String message) {
        statusLabel.setText(message);
        System.out.println(message);
    }
}