package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AJ_T2_PasswordField extends Application {

    @Override
    public void start(Stage stage1) throws Exception {

        //Creo campo contrasena
        PasswordField pf1 = new PasswordField();
        pf1.setMinWidth(250);
        //Creo la fuente
        Font fontTNR = new Font("Times New Roman", 24);
        pf1.setFont(fontTNR);

        //Guardo todos los elementos en un HBox
        HBox vb1 = new HBox();
        vb1.getChildren().add(pf1);

        //Muestro la escena
        Scene scene1 = new Scene(vb1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 TextField - Félix Corral Tejero");
        stage1.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
