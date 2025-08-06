package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AD_T2_CheckBox extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {
        //Declaro 2 CheckBox
        CheckBox ch1 = new CheckBox("Opción 1");
        CheckBox ch2 = new CheckBox("Opción 2");

        //Les asigno una fuente
        Font font4 = new Font("Times New Roman", 32);
        ch1.setFont(font4);
        ch2.setFont(font4);

        //Guardo todos los elementos en un hBox
        HBox hB1 = new HBox();
        hB1.getChildren().add(ch1);
        hB1.getChildren().add(ch2);

        //Muestro la escena
        Scene scene1= new Scene(hB1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 CheckBox - Félix Corral Tejero");
        stage1.show();

    }
}
