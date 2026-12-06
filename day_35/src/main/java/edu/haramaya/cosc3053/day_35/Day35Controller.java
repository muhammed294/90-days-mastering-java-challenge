package edu.haramaya.cosc3053.day_35;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextInputDialog;

import java.util.Optional;

public class Day35Controller {

    private static final String NO_NAME = "(none)";

    // controls from the FXML (names must match the fx:id values)
    @FXML private Label nameLabel;
    @FXML private Label statusLabel;

    // 35.1: the data that the dialogs change
    private String currentName = "Untitled";

    @FXML
    private void initialize() {
        showName();
        System.out.println("Current name: " + currentName);
    }

    // 35.1: one place that builds every Alert, and gives it an owner
    private Alert buildAlert(Alert.AlertType type, String title, String header, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.initOwner(nameLabel.getScene().getWindow());
        return alert;
    }

    // 35.2: INFORMATION alert
    @FXML
    private void onInfo() {
        buildAlert(Alert.AlertType.INFORMATION, "Information", "Welcome",
                "This is an information alert.").showAndWait();
        report("Info alert closed");
    }

    // 35.2: ERROR alert
    @FXML
    private void onError() {
        buildAlert(Alert.AlertType.ERROR, "Error", "Something went wrong",
                "This is an error alert.").showAndWait();
        report("Error alert closed");
    }

    // 35.2: TextInputDialog, with validation
    @FXML
    private void onRename() {
        TextInputDialog dialog = new TextInputDialog(currentName);
        dialog.setTitle("Rename");
        dialog.setHeaderText("Enter a new name");
        dialog.setContentText("Name:");
        dialog.initOwner(nameLabel.getScene().getWindow());

        Optional<String> result = dialog.showAndWait();

        if (result.isEmpty()) {                       // the user clicked Cancel
            report("Rename cancelled");
            return;
        }
        String newName = result.get().trim();
        if (newName.isEmpty()) {                      // the user clicked OK with a blank text
            buildAlert(Alert.AlertType.ERROR, "Invalid name", null,
                    "Name cannot be blank.").showAndWait();
            reject("Name cannot be blank.");
            return;
        }
        String oldName = currentName;
        currentName = newName;
        showName();
        report("Renamed: " + oldName + " -> " + newName);
    }

    // 35.2: CONFIRMATION alert (and a WARNING when there is nothing to delete)
    @FXML
    private void onDelete() {
        if (currentName.equals(NO_NAME)) {
            buildAlert(Alert.AlertType.WARNING, "Nothing to delete", null,
                    "There is no name to delete.").showAndWait();
            report("Nothing to delete");
            return;
        }

        Alert confirm = buildAlert(Alert.AlertType.CONFIRMATION, "Delete",
                "Delete '" + currentName + "'?", "This cannot be undone.");
        Optional<ButtonType> result = confirm.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            String deleted = currentName;
            currentName = NO_NAME;
            showName();
            report("Deleted: " + deleted);
        } else {
            report("Delete cancelled");
        }
    }

    private void showName() {
        nameLabel.setText("Current name: " + currentName);
    }

    // 35.3: confirm each result
    private void report(String message) {
        statusLabel.setText(message);
        System.out.println(message);
    }

    private void reject(String message) {
        statusLabel.setText("Error: " + message);
        System.out.println("Rejected: " + message);
    }
}