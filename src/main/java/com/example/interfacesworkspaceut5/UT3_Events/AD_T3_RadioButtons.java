package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AD_T3_RadioButtons extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        //Creación elementos
        RadioButton rb1 = new RadioButton("Opción 1");
        RadioButton rb2 = new RadioButton("Opción 2");

        //Para que los botones hagan Toggle
        ToggleGroup group1 = new ToggleGroup();
        group1.getToggles().addAll(rb1,rb2);

        Button button1 = new Button("Enviar");
        Label label1 = new Label(); //Lo dejo vacío

        Font fuente = new Font("Arial", 24);
        rb1.setFont(fuente);
        rb2.setFont(fuente);
        button1.setFont(fuente);
        label1.setFont(fuente);

        button1.setOnAction(e ->{
            //If botones seleccionados
            if (rb1.isSelected()) {
                label1.setText(rb1.getText());
                label1.setTextFill(Color.GREEN);
            } else if (rb2.isSelected()) {
                label1.setText(rb2.getText());
                label1.setTextFill(Color.RED);
            } else {
                label1.setText("Por favor, seleccione una opción");
            }
        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(rb1);
        vb1.getChildren().add(rb2);
        vb1.getChildren().add(button1);
        vb1.getChildren().add(label1);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 RadioButtons - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
