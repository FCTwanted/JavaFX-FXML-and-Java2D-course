package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AI_T2_TextField extends Application {

    @Override
    public void start(Stage stage1) throws Exception {

        //Creo campo de texto
        TextField tf1 = new TextField();
        tf1.setText("Valor por defecto");
        tf1.setMinWidth(250);

        //Creo la fuente
        Font fontTNR = new Font("Times New Roman", 24);
        tf1.setFont(fontTNR);

        //Guardo todos los elementos en un HBox
        HBox hb1 = new HBox();
        hb1.getChildren().add(tf1);

        //Muestro la escena
        Scene scene1 = new Scene(hb1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 TextField - Félix Corral Tejero");
        stage1.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
