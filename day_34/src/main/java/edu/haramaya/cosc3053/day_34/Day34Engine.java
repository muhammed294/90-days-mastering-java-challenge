package edu.haramaya.cosc3053.day_34;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day34Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day34Engine.class.getResource("day34-view.fxml"));
        Scene scene = new Scene(loader.load(), 520, 360);
        stage.setTitle("Day 34: Menus & Context Menu");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 34.1: Initialize core components for Navigation Systems — MenuBar, Menu & ContextMenu
        // TODO 34.2: Execute task logic and validate invariants
        // TODO 34.3: Output confirmation results
        System.out.println("=== DAY 34: NAVIGATION SYSTEMS — MENUBAR, MENU & CONTEXTMENU ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}