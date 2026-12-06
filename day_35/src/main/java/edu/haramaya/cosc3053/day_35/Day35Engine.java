package edu.haramaya.cosc3053.day_35;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Day35Engine extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(Day35Engine.class.getResource("day35-view.fxml"));
        Scene scene = new Scene(loader.load(), 480, 160);
        stage.setTitle("Day 35: Modal Dialogs");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 35.1: Initialize core components for Modal Dialogs — Alert Popups & TextInputDialog
        // TODO 35.2: Execute task logic and validate invariants
        // TODO 35.3: Output confirmation results
        System.out.println("=== DAY 35: MODAL DIALOGS — ALERT POPUPS & TEXTINPUTDIALOG ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}