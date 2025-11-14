package com.example.empresaseguridad.viewController;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class PrimaryViewController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button primaryButton;

    @FXML
    void onOpenCrudCliente(ActionEvent event) {

    }

    @FXML
    void initialize() {
        assert primaryButton != null : "fx:id=\"primaryButton\" was not injected: check your FXML file 'primary.fxml'.";

    }

}
