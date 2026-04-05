module com.example.tripcost {
    requires javafx.controls;
    requires javafx.fxml;

    requires java.sql;

    opens com.example.tripcost to javafx.fxml;
    opens com.example.tripcost.controller to javafx.fxml;

    exports com.example.tripcost;
    exports com.example.tripcost.controller;
}