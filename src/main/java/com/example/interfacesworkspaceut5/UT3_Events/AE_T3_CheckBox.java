package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class AE_T3_CheckBox extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        //Creación elementos
        CheckBox ch1 = new CheckBox("Rojo");
        CheckBox ch2 = new CheckBox("Azul");
        CheckBox ch3 = new CheckBox("Verde");

        Button button1 = new Button("Enviar");
        Label label1 = new Label(); //Lo dejo vacío

        Font fuente = new Font("Arial", 24);
        ch1.setFont(fuente);
        ch2.setFont(fuente);
        ch3.setFont(fuente);
        button1.setFont(fuente);
        label1.setFont(fuente);

        button1.setOnAction(e ->{
            label1.setText("");
            if(ch1.isSelected()) {
                label1.setText(label1.getText()+ch1.getText());
            }
            if(ch2.isSelected()) {
                label1.setText(label1.getText()+ch2.getText());
            }
            if(ch3.isSelected()) {
                label1.setText(label1.getText()+ch3.getText());
            }
            if(!ch1.isSelected() && !ch2.isSelected() && !ch3.isSelected()) {
                label1.setText("Por favor, seleccione una opción.");
            }

        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(ch1);
        vb1.getChildren().add(ch2);
        vb1.getChildren().add(ch3);
        vb1.getChildren().add(button1);
        vb1.getChildren().add(label1);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 RadioButtons - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
