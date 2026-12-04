package edu.haramaya.cosc3053.day_31;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class HelloController {

    // data carrier (Days 15-16)
    public record Student(String name, String dept, double gpa) {}

    // 31.1: controls from the FXML (names must match the fx:id values)
    @FXML private ComboBox<String> deptCombo;
    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> deptColumn;
    @FXML private TableColumn<Student, Double> gpaColumn;
    @FXML private ListView<String> nameList;
    @FXML private Label countLabel;

    // 31.1: the data, as observable lists
    private final ObservableList<Student> roster = FXCollections.observableArrayList(
            new Student("Abebe", "CS", 3.85),
            new Student("Kebede", "IS", 3.20),
            new Student("Almaz", "CS", 3.90),
            new Student("Sara", "IS", 3.40)
    );
    private final FilteredList<Student> filtered = new FilteredList<>(roster, s -> true);
    private final ObservableList<String> names = FXCollections.observableArrayList();

    // 31.2: called by JavaFX after the FXML is loaded
    @FXML
    private void initialize() {
        // each column: which value of the Student to show
        nameColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().name()));
        deptColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().dept()));
        gpaColumn.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().gpa()));

        table.setItems(filtered);
        nameList.setItems(names);
        deptCombo.setItems(FXCollections.observableArrayList("All", "CS", "IS"));

        System.out.println("Roster loaded: " + roster.size() + " students");
        refresh();
    }

    // 31.2: connected to the ComboBox in the FXML with onAction="#onDeptSelected"
    @FXML
    private void onDeptSelected() {
        String dept = deptCombo.getValue();
        filtered.setPredicate(s -> dept == null || dept.equals("All") || s.dept().equals(dept));
        refresh();
    }

    // 31.3: update the name list and the count, and confirm in the console
    private void refresh() {
        names.setAll(filtered.stream().map(Student::name).toList());
        countLabel.setText("Students shown: " + filtered.size());
        System.out.println("Shown " + filtered.size() + ": " + names);
    }
}