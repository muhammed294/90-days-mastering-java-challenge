package edu.haramaya.cosc3053.day_26;


import javafx.application.Application;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    // Prints the scene graph as an indented tree
    private static void printTree(Node node, int depth) {
        System.out.println("  ".repeat(depth) + node.getClass().getSimpleName());
        if (node instanceof Pane pane) {
            for (Node child : pane.getChildren()) {
                printTree(child, depth + 1);
            }
        }
    }

    @Override
    public void start(Stage stage) {
        // 26.1: build the nodes and connect them
        Label title = new Label("Scene Graph Demo");
        Label first = new Label("Left");
        Label second = new Label("Right");
        HBox row = new HBox(10, first, second);
        VBox root = new VBox(10, title, row);

        Scene scene = new Scene(root, 400, 200);
        stage.setTitle("Day 26: Scene Graph");
        stage.setScene(scene);
        stage.show();

        // 26.2: check the links between stage, scene, and root
        System.out.println("Stage has scene: " + (stage.getScene() == scene));
        System.out.println("Scene has root: " + (scene.getRoot() == root));

        // print the whole tree
        printTree(root, 0);

        // parent and scene links of one node
        System.out.println("Parent of 'first': " + first.getParent().getClass().getSimpleName());
        System.out.println("'first' belongs to scene: " + (first.getScene() == scene));

        // one-parent rule: adding 'first' to root moves it out of 'row'
        root.getChildren().add(first);
        System.out.println("After moving 'first' to root:");
        printTree(root, 0);

        // 26.3: confirm
        System.out.println("Children of row: " + row.getChildren().size());
    }

    public static void main(String[] args) {
        // TODO 26.1: Initialize core components for Stage, Scene & Scene Graph Topology
        // TODO 26.2: Execute task logic and validate invariants
        // TODO 26.3: Output confirmation results
        System.out.println("=== DAY 26: STAGE, SCENE & SCENE GRAPH TOPOLOGY ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}
