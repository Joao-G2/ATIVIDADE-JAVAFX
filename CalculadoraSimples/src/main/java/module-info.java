module com.example.calculadorasimples {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.calculadorasimples to javafx.fxml;
    exports com.example.calculadorasimples;
}