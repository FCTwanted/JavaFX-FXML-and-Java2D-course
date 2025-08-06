package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class AA_HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}