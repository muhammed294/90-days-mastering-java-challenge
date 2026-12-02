module edu.haramaya.cosc3053.day_29 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.haramaya.cosc3053.day_29 to javafx.fxml;
    exports edu.haramaya.cosc3053.day_29;
}