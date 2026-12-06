module edu.haramaya.cosc3053.day_35 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.haramaya.cosc3053.day_35 to javafx.fxml;
    exports edu.haramaya.cosc3053.day_35;
}