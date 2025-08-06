package com.example.interfacesworkspaceut5.UT4_FXML.AA_Contador;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class HelloController {

    static int cont = 0;
    @FXML private Button button1;
    @FXML private Button button2;
    @FXML private Label label1;

    @FXML void incrementoContador(ActionEvent event) {
        cont++; label1.setText(String.valueOf(cont));
    }
    @FXML void resetContador(ActionEvent event) {
        cont=0; label1.setText(String.valueOf(cont));
    }

}
