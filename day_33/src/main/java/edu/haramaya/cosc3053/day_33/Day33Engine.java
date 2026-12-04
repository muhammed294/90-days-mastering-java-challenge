package edu.haramaya.cosc3053.day_33;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day33Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day33Engine.class.getResource("day33-view.fxml"));
        Scene scene = new Scene(loader.load(), 560, 520);
        stage.setTitle("Day 33: Student Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 33.1: Initialize core components for Milestone 2 Capstone — JavaFX Desktop Student Manager
        // TODO 33.2: Execute task logic and validate invariants
        // TODO 33.3: Output confirmation results
        System.out.println("=== DAY 33: MILESTONE 2 CAPSTONE — JAVAFX DESKTOP STUDENT MANAGER ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}