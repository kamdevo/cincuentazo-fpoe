module com.example.cincuentazo {
    requires javafx.controls;
    requires javafx.fxml;

    // The FXML loader needs to reach the @FXML fields and methods of the controllers
    opens com.example.cincuentazo.controllers to javafx.fxml;
    exports com.example.cincuentazo;
}
