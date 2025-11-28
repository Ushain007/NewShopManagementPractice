module com.example.oop0025shopmanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.oop0025shopmanagement to javafx.fxml;
    exports com.example.oop0025shopmanagement;
}