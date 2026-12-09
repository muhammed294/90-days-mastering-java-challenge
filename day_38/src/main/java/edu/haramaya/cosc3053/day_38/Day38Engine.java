package edu.haramaya.cosc3053.day_38;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day38Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day38Engine.class.getResource("day38-view.fxml"));
        Scene scene = new Scene(loader.load());
        stage.setTitle("Day 38: Async Tasks");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 38.1: Initialize core components for Async GUI Tasks — Task, Service & Platform.runLater
        // TODO 38.2: Execute task logic and validate invariants
        // TODO 38.3: Output confirmation results
        System.out.println("=== DAY 38: ASYNC GUI TASKS — TASK, SERVICE & PLATFORM.RUNLATER ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}