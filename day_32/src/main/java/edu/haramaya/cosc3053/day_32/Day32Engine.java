package edu.haramaya.cosc3053.day_32;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day32Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day32Engine.class.getResource("day32-view.fxml"));
        Scene scene = new Scene(loader.load(), 440, 340);
        stage.setTitle("Day 32: Property Bindings");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 32.1: Initialize core components for Reactive Property Bindings — StringProperty & DoubleProperty
        // TODO 32.2: Execute task logic and validate invariants
        // TODO 32.3: Output confirmation results
        System.out.println("=== DAY 32: REACTIVE PROPERTY BINDINGS — STRINGPROPERTY & DOUBLEPROPERTY ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}