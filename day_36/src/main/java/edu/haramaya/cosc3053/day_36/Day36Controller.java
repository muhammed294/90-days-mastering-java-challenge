package edu.haramaya.cosc3053.day_36;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class Day36Controller {

    // controls from the FXML (names must match the fx:id values)
    @FXML private VBox root;
    @FXML private Label titleLabel;
    @FXML private TextField nameField;
    @FXML private Button validateButton;
    @FXML private Label statusLabel;

    private boolean dark = false;

    @FXML
    private void initialize() {
        // a pseudo-class is just a state: :hover is the boolean property "hover" (Day 32)
        validateButton.hoverProperty().addListener((obs, was, isHover) ->
                System.out.println("Validate button hover: " + isHover));

        // 36.3: confirm the starting state
        System.out.println("Stylesheets on root: " + root.getStylesheets().size());
        System.out.println("Title has class 'title': " + titleLabel.getStyleClass().contains("title"));
    }

    // 36.2: validate, then change only the style CLASSES
    @FXML
    private void onValidate() {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            setStyleClass(nameField, "field-error", true);
            showStatus("Name is required", "status-error");
            System.out.println("Rejected: Name is required");
        } else {
            setStyleClass(nameField, "field-error", false);
            showStatus("Hello, " + name, "status-ok");
            System.out.println("Valid: " + name);
        }
    }

    // 36.2: switch the theme by adding or removing one class on the root
    @FXML
    private void onToggleTheme() {
        dark = !dark;
        setStyleClass(root, "dark", dark);
        System.out.println("Dark theme: " + dark);
    }

    // adds or removes a class (removing first prevents duplicates)
    private void setStyleClass(Node node, String name, boolean on) {
        node.getStyleClass().remove(name);
        if (on) {
            node.getStyleClass().add(name);
        }
    }

    private void showStatus(String text, String statusClass) {
        statusLabel.setText(text);
        setStyleClass(statusLabel, "status-ok", false);
        setStyleClass(statusLabel, "status-error", false);
        setStyleClass(statusLabel, statusClass, true);
    }
}