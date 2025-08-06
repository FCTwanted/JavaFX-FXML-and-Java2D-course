package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AF_T2_Ejercicio1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {
        //Creo Label, RadioButtons, Boton y Fuente
        Label label1=new Label("¿Cuánto es 20 + 20?");
        RadioButton ch1 = new RadioButton("60");
        RadioButton ch2 = new RadioButton("30");
        RadioButton ch3 = new RadioButton("40");
        RadioButton ch4 = new RadioButton("50");
        Button boton1=new Button("Enviar");
        Font font4 = new Font("Arial", 16);
        //asigno propiedades
        ch1.setFont(font4);
        ch2.setFont(font4);
        ch3.setFont(font4);
        ch4.setFont(font4);
        label1.setFont(font4);
        boton1.setFont(font4);

        //Para que los botones hagan Toggle
        ToggleGroup group1 = new ToggleGroup();
        group1.getToggles().addAll(ch1,ch2,ch3, ch4);

        //Guardo todos los elementos en un Vbox
        VBox hB1 = new VBox();
        hB1.getChildren().addAll(label1,ch1, ch2, ch3, ch4,boton1);

        //Muestro la escena
        Scene scene1= new Scene(hB1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 Ejercicio 1 - Félix Corral Tejero");
        stage1.show();

    }
}
