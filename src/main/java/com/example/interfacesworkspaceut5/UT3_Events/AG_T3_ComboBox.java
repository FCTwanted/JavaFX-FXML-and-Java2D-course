package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AG_T3_ComboBox extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        //Creo ComboBox
        ComboBox comboBox1 = new ComboBox<>();
        comboBox1.getItems().addAll("Opción 1", "Opción 2", "Opción 3");

        //Creación button y label
        Button button1 = new Button("Submit");
        Label label1 = new Label(); //Vacio inicialmente

        button1.setOnAction(e ->{
            if (comboBox1.getValue()!=null) {
                label1.setText("Has elegido la opción: " + comboBox1.getValue());
            } else {
                label1.setText("Por favor, elija una opción");
            }
        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(comboBox1);
        vb1.getChildren().add(button1);
        vb1.getChildren().add(label1);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 Button D - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
