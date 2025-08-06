package com.example.interfacesworkspaceut5.UT4_FXML.AB_Login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class HelloController {

    @FXML
    private Button button1;

    @FXML
    private CheckBox ch1;

    @FXML
    private Label label1;

    @FXML
    private Label label2;

    @FXML
    private Label label3;

    @FXML
    private Label label4;

    @FXML
    private PasswordField passfield1;

    @FXML
    private TextField textfield1;

    @FXML
    private TextField textViewPass;

    @FXML
    void onTyped() {
        //Verifico si ambos campos tienen texto
        boolean isUsernameFilled = !textfield1.getText().trim().isEmpty();
        boolean isPasswordFilled = !passfield1.getText().trim().isEmpty();
        boolean isTextPasswordFilled = !textViewPass.getText().trim().isEmpty();

        //Habilito o deshabilita el botón según los valores
        if (isUsernameFilled && (isPasswordFilled || isTextPasswordFilled)) {
            button1.setDisable(false); //Habilito el botón
        } else {
            button1.setDisable(true); //Deshabilito el botón
        }
    }

    @FXML
    void showPass(ActionEvent event) {
        //Coloco un TextField por encima del PassField
        if (ch1.isSelected()) {
            passfield1.setVisible(false);
            textViewPass.setText(passfield1.getText());
            textViewPass.setVisible(true);
        } else {
            passfield1.setVisible(true);
            passfield1.setText(textViewPass.getText());
            textViewPass.setVisible(false);
        }
    }

    @FXML
    void singIn(ActionEvent event) {

    }

}
