package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AE_T2_RadioButton extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {
        //Declaro 3 RadioButton
        RadioButton rb1 = new RadioButton("Opción 1");
        RadioButton rb2 = new RadioButton("Opción 2");
        RadioButton rb3 = new RadioButton("Opción 3");

        //Para que los botones hagan Toggle
        ToggleGroup group1 = new ToggleGroup();
        group1.getToggles().addAll(rb1,rb2,rb3);

        //Les asigno una fuente
        Font font4 = new Font("Times New Roman", 32);
        rb1.setFont(font4);
        rb2.setFont(font4);
        rb3.setFont(font4);

        //Guardo todos los elementos en un Vbox
        VBox hB1 = new VBox();
        hB1.getChildren().addAll(rb1, rb2, rb3);

        //Muestro la escena
        Scene scene1= new Scene(hB1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 RadioButton - Félix Corral Tejero");
        stage1.show();

    }
}
