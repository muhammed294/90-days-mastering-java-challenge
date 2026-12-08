package edu.haramaya.cosc3053.day_37;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day37Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day37Engine.class.getResource("day37-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Day 37: Canvas & 2D Drawings");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 37.1: Initialize core components for Vector Graphics & Shapes — Canvas & 2D Drawings
        // TODO 37.2: Execute task logic and validate invariants
        // TODO 37.3: Output confirmation results
        System.out.println("=== DAY 37: VECTOR GRAPHICS & SHAPES — CANVAS & 2D DRAWINGS ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}