package edu.haramaya.cosc3053.day29;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ControlsApp extends Application {

    @Override
    public void start(Stage stage) {
        Label nameLabel = new Label("Name:");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");

        CheckBox agree = new CheckBox("I confirm the information is correct");

        Button submit = new Button("Submit");
        Label result = new Label();

        submit.setOnAction(event -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                result.setText("Please enter your name.");
            } else if (!agree.isSelected()) {
                result.setText("Please tick the confirmation box.");
            } else {
                result.setText("Registered: " + name);
            }
        });

        VBox root = new VBox(10, nameLabel, nameField, agree, submit, result);
        root.setPadding(new Insets(20));

        stage.setTitle("Day 29: UI Controls");
        stage.setScene(new Scene(root, 350, 220));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}