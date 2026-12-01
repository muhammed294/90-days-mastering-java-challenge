package edu.haramaya.cosc3053.day30;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EventApp extends Application {

    private int clicks = 0;
    private Label counter;

    @Override
    public void start(Stage stage) {
        counter = new Label("Clicks: 0");
        Button clickButton = new Button("Click me");
        Button resetButton = new Button("Reset");

        // Handler 1: a lambda, written in place
        clickButton.setOnAction(event -> {
            clicks++;
            counter.setText("Clicks: " + clicks);
        });

        // Handler 2: a method reference, pointing to a named method
        resetButton.setOnAction(this::handleReset);

        VBox root = new VBox(10, counter, new HBox(10, clickButton, resetButton));
        root.setPadding(new Insets(20));

        stage.setTitle("Day 30: Event Handling");
        stage.setScene(new Scene(root, 300, 130));
        stage.show();
    }

    private void handleReset(ActionEvent event) {
        clicks = 0;
        counter.setText("Clicks: 0");
    }

    public static void main(String[] args) {
        launch(args);
    }
}