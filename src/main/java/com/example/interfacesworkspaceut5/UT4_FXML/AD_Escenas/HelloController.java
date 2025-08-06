package com.example.interfacesworkspaceut5.UT4_FXML.AD_Escenas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {

    @FXML
    private Button btn1;

    @FXML
    private Label label1;

    @FXML
    private Button btn2;

    @FXML
    private Label label2;

    @FXML
    private Label label3;

    @FXML
    private TextField textfield1;

    @FXML
    private Label label4;

    @FXML
    private TextField textfield2;

    @FXML
    private void cambiarEscena2(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(
                "/com/example/interfacesworkspaceut5/escenas2.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        HelloController controller = fxmlLoader.getController();
        controller.label4.setText(textfield1.getText());

        Stage stage = (Stage) btn1.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void cambiarEscena1(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(
                "/com/example/interfacesworkspaceut5/escenas1.fxml"));
        Scene scene1 = new Scene(fxmlLoader.load());

        HelloController controller = fxmlLoader.getController();
        controller.label3.setText(textfield2.getText());

        Stage stage = (Stage) btn2.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene1); //necesito pasarle la escena al stage.
    }

}
