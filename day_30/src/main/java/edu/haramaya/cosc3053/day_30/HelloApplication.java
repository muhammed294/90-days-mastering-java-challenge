package edu.haramaya.cosc3053.day_30;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    // instance fields: handlers can read and change them
    private final Label status = new Label("No clicks yet");
    private int clicks = 0;

    // every handler ends up here, so each event is counted once
    private void register(String how) {
        clicks++;
        status.setText("Clicks: " + clicks + " (last: " + how + ")");
        System.out.println("Event #" + clicks + " via " + how);
    }

    // a normal method that can be used as a method reference
    private void handleClick(ActionEvent event) {
        Button source = (Button) event.getSource();   // which button was clicked?
        register("method reference (" + source.getText() + ")");
    }

    @Override
    public void start(Stage stage) {
        // 30.1: create the controls
        Button anonymousButton = new Button("Anonymous Class");
        Button lambdaButton = new Button("Lambda");
        Button referenceButton = new Button("Method Reference");
        TextField input = new TextField();
        input.setPromptText("Type something and press Enter");

        // 30.2: style 1: anonymous class (long form)
        anonymousButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                register("anonymous class");
            }
        });

        // style 2: lambda (short form)
        lambdaButton.setOnAction(event -> register("lambda"));

        // style 3: method reference (shortest form, no parentheses after the name)
        referenceButton.setOnAction(this::handleClick);

        // the Enter key in a TextField also fires an ActionEvent
        input.setOnAction(event -> register("Enter key: " + input.getText()));

        HBox buttons = new HBox(10, anonymousButton, lambdaButton, referenceButton);
        VBox root = new VBox(12, status, buttons, input);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 480, 160);
        stage.setTitle("Day 30: Event Handling");
        stage.setScene(scene);
        stage.show();

        // 30.3: confirm the starting state
        System.out.println("Handlers attached: 4");
        System.out.println("Clicks at start: " + clicks);
    }

    public static void main(String[] args) {
        // TODO 30.1: Initialize core components for Event Handling — ActionEvents & Functional Lambdas
        // TODO 30.2: Execute task logic and validate invariants
        // TODO 30.3: Output confirmation results
        System.out.println("=== DAY 30: EVENT HANDLING — ACTIONEVENTS & FUNCTIONAL LAMBDAS ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}