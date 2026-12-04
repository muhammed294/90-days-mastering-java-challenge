module edu.haramaya.cosc3053.day_33 {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.haramaya.cosc3053.day_33 to javafx.fxml;
    exports edu.haramaya.cosc3053.day_33;
}