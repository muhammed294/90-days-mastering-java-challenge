package edu.haramaya.cosc3053.day_25;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    // Lifecycle step 1: build and show the window
    @Override
    public void start(Stage stage) {
        System.out.println("start() called on thread: " + Thread.currentThread().getName());

        Label label = new Label("Hello JavaFX - Day 25");
        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 400, 200);

        stage.setTitle("Day 25: JavaFX Lifecycle");
        stage.setScene(scene);
        stage.show();
    }

    // Lifecycle step 2: runs when the window closes
    @Override
    public void stop() {
        System.out.println("stop() called: application closing.");
    }

    public static void main(String[] args) {
        System.out.println("=== DAY 25: OPENJFX BOOTSTRAPPING & APPLICATION LIFECYCLE ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}