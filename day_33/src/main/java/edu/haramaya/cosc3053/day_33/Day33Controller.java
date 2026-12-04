package edu.haramaya.cosc3053.day_33;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Day33Controller {

    // 33.1: the model. Private data, validation inside, ID cannot change (Day 5)
    public static final class Student {
        private final String id;
        private final StringProperty name = new SimpleStringProperty();
        private final StringProperty dept = new SimpleStringProperty();
        private final DoubleProperty gpa = new SimpleDoubleProperty();

        public Student(String id, String name, String dept, double gpa) {
            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("ID cannot be blank.");
            }
            this.id = id.trim();
            update(name, dept, gpa);
        }

        // check everything first, then change (Day 6)
        public void update(String name, String dept, double gpa) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Name cannot be blank.");
            }
            if (dept == null || dept.isBlank()) {
                throw new IllegalArgumentException("Select a department.");
            }
            if (gpa < 0.0 || gpa > 4.0) {
                throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
            }
            this.name.set(name.trim());
            this.dept.set(dept);
            this.gpa.set(gpa);
        }

        public String getId() { return id; }
        public String getName() { return name.get(); }
        public StringProperty nameProperty() { return name; }
        public StringProperty deptProperty() { return dept; }
        public DoubleProperty gpaProperty() { return gpa; }
    }

    // controls from the FXML (names must match the fx:id values)
    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> deptCombo;
    @FXML private TextField gpaField;
    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, String> idColumn;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> deptColumn;
    @FXML private TableColumn<Student, Number> gpaColumn;
    @FXML private Label statusLabel;
    @FXML private Label countLabel;

    // 33.1: the data
    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        students.add(new Student("S101", "Abebe", "CS", 3.85));
        students.add(new Student("S102", "Kebede", "IS", 3.20));

        // each column shows one value of the Student; properties keep the table up to date
        idColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getId()));
        nameColumn.setCellValueFactory(cell -> cell.getValue().nameProperty());
        deptColumn.setCellValueFactory(cell -> cell.getValue().deptProperty());
        gpaColumn.setCellValueFactory(cell -> cell.getValue().gpaProperty());

        table.setItems(students);
        deptCombo.setItems(FXCollections.observableArrayList("CS", "IS", "IT"));

        // the count label follows the size of the list (Day 32)
        countLabel.textProperty().bind(Bindings.size(students).asString("Students: %d"));

        // selecting a row fills the form, and locks the ID field
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldStudent, selected) -> {
            if (selected == null) {
                idField.setDisable(false);
            } else {
                idField.setText(selected.getId());
                nameField.setText(selected.getName());
                deptCombo.setValue(selected.deptProperty().get());
                gpaField.setText(String.valueOf(selected.gpaProperty().get()));
                idField.setDisable(true);
            }
        });

        // 33.3: confirm the starting state
        System.out.println("Students loaded: " + students.size());
    }

    // 33.2: Create
    @FXML
    private void onAdd() {
        try {
            Student student = new Student(idField.getText(), nameField.getText(),
                    deptCombo.getValue(), parseGpa());
            boolean duplicate = students.stream()
                    .anyMatch(s -> s.getId().equalsIgnoreCase(student.getId()));
            if (duplicate) {
                throw new IllegalArgumentException("Duplicate ID: " + student.getId());
            }
            students.add(student);
            success("Added: " + student.getName());
            clearForm();
        } catch (IllegalArgumentException e) {
            reject(e.getMessage());
        }
    }

    // 33.2: Update
    @FXML
    private void onUpdate() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            reject("Select a student to update.");
            return;
        }
        try {
            selected.update(nameField.getText(), deptCombo.getValue(), parseGpa());
            success("Updated: " + selected.getName());
        } catch (IllegalArgumentException e) {
            reject(e.getMessage());
        }
    }

    // 33.2: Delete
    @FXML
    private void onDelete() {
        Student selected = table.getSelectionModel().getSelectedItem();
        if (selected == null) {
            reject("Select a student to delete.");
            return;
        }
        students.remove(selected);
        success("Deleted: " + selected.getName());
        clearForm();
    }

    @FXML
    private void onClear() {
        clearForm();
        success("Form cleared");
    }

    private double parseGpa() {
        try {
            return Double.parseDouble(gpaField.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("GPA must be a number.");
        }
    }

    private void clearForm() {
        table.getSelectionModel().clearSelection();
        idField.clear();
        nameField.clear();
        deptCombo.setValue(null);
        gpaField.clear();
    }

    private void success(String message) {
        statusLabel.setText(message);
        System.out.println(message);
    }

    private void reject(String message) {
        statusLabel.setText("Error: " + message);
        System.out.println("Rejected: " + message);
    }
}