package edu.haramaya.cosc3053.day_36;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day36Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day36Engine.class.getResource("day36-view.fxml"));
        Scene scene = new Scene(loader.load(), 480, 260);
        stage.setTitle("Day 36: CSS Styling");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 36.1: Initialize core components for CSS Styling — External Stylesheets & Pseudo-Classes
        // TODO 36.2: Execute task logic and validate invariants
        // TODO 36.3: Output confirmation results
        System.out.println("=== DAY 36: CSS STYLING — EXTERNAL STYLESHEETS & PSEUDO-CLASSES ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}