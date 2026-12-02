package edu.haramaya.cosc3053.day_27;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        // 27.1: create the controls and the panes
        Label title = new Label("Day 27: Layout Panes");

        VBox menu = new VBox(10, new Button("Home"), new Button("Courses"), new Button("Grades"));
        menu.setPadding(new Insets(10));

        TextArea content = new TextArea("Center area: it grows and shrinks with the window.");

        Label status = new Label("Status: Ready");
        HBox bottom = new HBox(10, status, new Button("OK"), new Button("Cancel"));
        bottom.setPadding(new Insets(10));
        bottom.setAlignment(Pos.CENTER_LEFT);

        // 27.2: the status label takes the extra width, pushing the buttons to the right
        HBox.setHgrow(status, Priority.ALWAYS);
        status.setMaxWidth(Double.MAX_VALUE);

        // place each pane in a BorderPane region
        BorderPane root = new BorderPane();
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);
        root.setLeft(menu);
        root.setCenter(content);
        root.setBottom(bottom);

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Day 27: VBox, HBox & BorderPane");
        stage.setScene(scene);
        stage.show();

        // 27.3: confirm the structure
        System.out.println("Top: " + root.getTop().getClass().getSimpleName());
        System.out.println("Left: " + root.getLeft().getClass().getSimpleName());
        System.out.println("Center: " + root.getCenter().getClass().getSimpleName());
        System.out.println("Bottom: " + root.getBottom().getClass().getSimpleName());
        System.out.println("Menu children: " + menu.getChildren().size());
        System.out.println("Bottom children: " + bottom.getChildren().size());
        System.out.println("Scene size: " + scene.getWidth() + " x " + scene.getHeight());
    }

    public static void main(String[] args) {
        // TODO 27.1: Initialize core components for Responsive Layout Panes — VBox, HBox & BorderPane
        // TODO 27.2: Execute task logic and validate invariants
        // TODO 27.3: Output confirmation results
        System.out.println("=== DAY 27: RESPONSIVE LAYOUT PANES — VBOX, HBOX & BORDERPANE ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}