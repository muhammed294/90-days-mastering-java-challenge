module edu.haramaya.cosc3053.day_39 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires com.h2database;


    opens edu.haramaya.cosc3053.day_39 to javafx.fxml;
    exports edu.haramaya.cosc3053.day_39;
}