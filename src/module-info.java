module tp2javafx {
    requires javafx.controls;
    requires javafx.fxml;

    opens javafx.example to javafx.fxml;
    exports javafx.example;
}