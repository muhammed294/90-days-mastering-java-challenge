package edu.haramaya.cosc3053.day_31;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(loader.load(), 520, 340);
        stage.setTitle("Day 31: ComboBox, ListView & TableView");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // TODO 31.1: Initialize core components for Advanced UI Controls — ComboBox, ListView & TableView
        // TODO 31.2: Execute task logic and validate invariants
        // TODO 31.3: Output confirmation results
        System.out.println("=== DAY 31: ADVANCED UI CONTROLS — COMBOBOX, LISTVIEW & TABLEVIEW ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}