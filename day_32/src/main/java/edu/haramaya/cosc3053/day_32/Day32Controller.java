package edu.haramaya.cosc3053.day_32;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class Day32Controller {

    // controls from the FXML (names must match the fx:id values)
    @FXML private TextField nameField;
    @FXML private TextField mirrorField;
    @FXML private Label greetingLabel;
    @FXML private Slider gpaSlider;
    @FXML private Label gpaLabel;

    // 32.1: the data, as properties (keep them as fields)
    private final StringProperty name = new SimpleStringProperty("Abebe");
    private final DoubleProperty gpa = new SimpleDoubleProperty(3.0);

    @FXML
    private void initialize() {
        // 32.2: bidirectional: both fields and the name property follow each other
        nameField.textProperty().bindBidirectional(name);
        mirrorField.textProperty().bindBidirectional(name);

        // bidirectional: the slider and the gpa property follow each other
        gpaSlider.valueProperty().bindBidirectional(gpa);

        // unidirectional: labels only display, they follow the properties
        greetingLabel.textProperty().bind(Bindings.concat("Hello, ", name, "!"));
        gpaLabel.textProperty().bind(Bindings.format("GPA: %.2f", gpa));

        // listeners: run every time a value changes
        name.addListener((obs, oldValue, newValue) ->
                System.out.println("name changed: '" + oldValue + "' -> '" + newValue + "'"));
        gpa.addListener((obs, oldValue, newValue) ->
                System.out.printf("gpa changed: %.2f -> %.2f%n", oldValue.doubleValue(), newValue.doubleValue()));

        // a bound property cannot be set by hand
        try {
            greetingLabel.setText("manual text");
        } catch (RuntimeException e) {
            System.out.println("Bound set rejected: " + e.getClass().getSimpleName());
        }

        // 32.3: confirm the starting state
        System.out.println("Initial greeting: " + greetingLabel.getText());
        System.out.println("Initial GPA label: " + gpaLabel.getText());
    }

    // connected to the button with onAction="#onUnbind"
    @FXML
    private void onUnbind() {
        greetingLabel.textProperty().unbind();
        greetingLabel.setText("Greeting unbound: typing no longer changes this text.");
        System.out.println("Greeting unbound");
    }
}