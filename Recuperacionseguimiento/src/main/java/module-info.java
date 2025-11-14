module com.example.empresaseguridad {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.empresaseguridad  to javafx.fxml;
    exports com.example.empresaseguridad ;


    exports com.example.empresaseguridad.viewController;
    opens com.example.empresaseguridad.viewController to javafx.fxml;


    exports com.example.empresaseguridad.controller;
    opens com.example.empresaseguridad.controller to javafx.fxml;
}
