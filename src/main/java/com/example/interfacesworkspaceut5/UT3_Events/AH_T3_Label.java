package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.Random;

public class AH_T3_Label extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        Label label1 = new Label("Haz click sobre este texto");
        Label label2 = new Label();
        Random random = new Random(); //Para generar aleatorios

        label1.setStyle("-fx-alignment: center");
        label2.setStyle("-fx-alignment: center");

        BorderPane.setAlignment(label1, Pos.CENTER);
        BorderPane.setAlignment(label2, Pos.CENTER);
        BorderPane borderPane2 = new BorderPane();
        borderPane2.setCenter(label1);
        borderPane2.setCenter(label2);

        Font fuente1 = new Font(20);
        Font fuente2 = new Font(Font.getDefault().getSize());

        label1.setOnMouseClicked( e -> {
            //Genero valores RGB aleatorios del 0 al 255
            int red = random.nextInt(256);
            int green = random.nextInt(256);
            int blue = random.nextInt(256);

            //Asigno los valores RGB al background de la etiqueta
            label1.setBackground(Background.fill(Color.rgb(red, green, blue)));
        });
        label1.setOnMousePressed( e -> {
            label2.setText("Estás pulsando");
        });
        label1.setOnMouseReleased( e -> {
                label1.setBackground(Background.fill(Color.WHITE));
            label2.setText("Has dejado de pulsar");
        });
        label1.setOnMouseEntered( e -> {
            label1.setFont(fuente1);
        });
        label1.setOnMouseExited( e -> {
            label1.setFont(fuente2);
            label1.setBackground(Background.fill(Color.WHITE));
        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(label1);
        vb1.getChildren().add(label2);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 Button D - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
