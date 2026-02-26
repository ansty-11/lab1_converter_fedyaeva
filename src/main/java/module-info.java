module com.example.lab1_converter_fedyaeva {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lab1_converter_fedyaeva to javafx.fxml;
    exports com.example.lab1_converter_fedyaeva;
}