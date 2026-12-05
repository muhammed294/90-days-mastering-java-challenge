package edu.haramaya.cosc3053.day_34;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.Label;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCombination;

import java.time.LocalDate;

public class Day34Controller {

    // controls from the FXML (names must match the fx:id values)
    @FXML private MenuBar menuBar;
    @FXML private MenuItem newItem;
    @FXML private MenuItem exitItem;
    @FXML private CheckMenuItem wrapItem;
    @FXML private TextArea editor;
    @FXML private Label statusLabel;

    @FXML
    private void initialize() {
        // 34.2: keyboard shortcuts (Ctrl on Windows, Command on Mac)
        newItem.setAccelerator(KeyCombination.keyCombination("Shortcut+N"));
        exitItem.setAccelerator(KeyCombination.keyCombination("Shortcut+Q"));

        // the text area's wrapping follows the check mark of the menu item (Day 32)
        editor.wrapTextProperty().bind(wrapItem.selectedProperty());
        wrapItem.selectedProperty().addListener((obs, oldValue, newValue) ->
                report("Word wrap: " + newValue));

        // 34.3: confirm the structure
        System.out.println("Menus in menu bar: " + menuBar.getMenus().size());
        System.out.println("Context menu items: " + editor.getContextMenu().getItems().size());
    }

    // File menu
    @FXML
    private void onNew() {
        editor.clear();
        wrapItem.setSelected(false);
        report("New document");
    }

    @FXML
    private void onExit() {
        report("Exit");
        Platform.exit();
    }

    // Edit menu (Insert Date and Clear are also used by the context menu)
    @FXML
    private void onInsertDate() {
        editor.appendText(LocalDate.now() + "\n");
        report("Inserted date");
    }

    @FXML
    private void onSelectAll() {
        editor.requestFocus();
        editor.selectAll();
        report("Selected all");
    }

    @FXML
    private void onClear() {
        editor.clear();
        report("Cleared");
    }

    // Help menu
    @FXML
    private void onAbout() {
        report("About: Day 34 Menu Demo");
    }

    private void report(String message) {
        statusLabel.setText(message);
        System.out.println(message);
    }
}