module com.example.luz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.luz to javafx.fxml;
    exports com.example.luz;
}