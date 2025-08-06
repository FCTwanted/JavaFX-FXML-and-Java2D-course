package com.example.interfacesworkspaceut5.UT2_Controls;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AM_T2_ComboBox extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        //Declaro un ComboBox
        ComboBox<String> comboBox1 = new ComboBox<>();
        comboBox1.setPromptText("Idioma"); //Valor encabezado
        //Valores del ComboBox
        comboBox1.getItems().add("Inglés");
        comboBox1.getItems().add("Francés");
        comboBox1.getItems().add("Alemán");
        comboBox1.getItems().add("Italiano");
        comboBox1.getItems().add("Español");

        //Otra forma de añadir elementos al ComboBox
        ComboBox<String> comboBox2 = new ComboBox<>();
        comboBox2.setPromptText("Nivel");
        comboBox2.getItems().addAll("A1", "A2","B1", "B2", "C1", "C2");

        //Guardo los elementos en un HBox
        HBox hB1 = new HBox();
        hB1.getChildren().addAll(comboBox1, comboBox2);

        //Muestro la escena
        Scene scene1 = new Scene(hB1, 500, 300);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 ComboBox - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}