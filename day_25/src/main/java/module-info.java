module edu.haramaya.cosc3053.day_25 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.haramaya.cosc3053.day_25 to javafx.fxml;
    exports edu.haramaya.cosc3053.day_25;
}