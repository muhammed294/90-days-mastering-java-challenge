package edu.haramaya.cosc3053.day_29;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        // 29.1: create the controls
        Label title = new Label("Student Registration");
        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Full name");

        CheckBox scholarship = new CheckBox("Scholarship student");
        CheckBox terms = new CheckBox("I accept the terms");

        Button submit = new Button("Submit");
        Button clear = new Button("Clear");
        Label result = new Label("");

        // 29.2: Submit handler: read the input, validate, react
        submit.setOnAction(event -> {
            String name = nameField.getText();

            if (name.isBlank()) {
                result.setText("Please enter your name.");
                System.out.println("Rejected: name is empty");
            } else if (!terms.isSelected()) {
                result.setText("Please accept the terms.");
                System.out.println("Rejected: terms not accepted");
            } else {
                result.setText("Registered: " + name.trim());
                System.out.println("Submitted: " + name.trim()
                        + " | Scholarship: " + scholarship.isSelected()
                        + " | Terms: " + terms.isSelected());
            }
        });

        // Clear handler: put every control back to its start state
        clear.setOnAction(event -> {
            nameField.clear();
            scholarship.setSelected(false);
            terms.setSelected(false);
            result.setText("");
            System.out.println("Form cleared");
        });

        // arrange the controls (Days 27-28)
        HBox nameRow = new HBox(10, nameLabel, nameField);
        nameRow.setAlignment(Pos.CENTER_LEFT);
        HBox buttons = new HBox(10, submit, clear);

        VBox root = new VBox(12, title, nameRow, scholarship, terms, buttons, result);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 400, 280);
        stage.setTitle("Day 29: UI Controls");
        stage.setScene(scene);
        stage.show();

        // 29.3: confirm the starting state
        System.out.println("Controls in form: " + root.getChildren().size());
        System.out.println("Name field starts empty: " + nameField.getText().isEmpty());
        System.out.println("Terms start unchecked: " + !terms.isSelected());
    }

    public static void main(String[] args) {
        // TODO 29.1: Initialize core components for UI Controls — Labels, TextFields, Buttons & CheckBoxes
        // TODO 29.2: Execute task logic and validate invariants
        // TODO 29.3: Output confirmation results
        System.out.println("=== DAY 29: UI CONTROLS — LABELS, TEXTFIELDS, BUTTONS & CHECKBOXES ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}