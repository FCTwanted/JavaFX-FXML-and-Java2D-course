package com.example.interfacesworkspaceut5.UT2_Controls;


import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AG_T2_Ejercicio2 extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        //Genero el espaciado de arriba con una etiqueta vacía
        Label head = new Label("");
        head.setStyle("-fx-alignment: center; -fx-background-color: pink");
        head.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        head.setMinHeight(25);

        //Botones de la columna izq
        CheckBox ch1 = new CheckBox("Extra Chees");
        CheckBox ch2 = new CheckBox("Pepperoni");
        CheckBox ch3 = new CheckBox("Saussage");
        //Los meto en VBox1
        VBox vB1 = new VBox();
        vB1.getChildren().addAll(ch1, ch2, ch3);
        vB1.setStyle("-fx-background-color: pink");
        vB1.setMinWidth(50);
        vB1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        //Botones de la columna der
        CheckBox ch4 = new CheckBox("Green Pepper");
        CheckBox ch5 = new CheckBox("Onion");
        CheckBox ch6 = new CheckBox("Anchovies");
        //Los meto en VBox2
        VBox vB2 = new VBox();
        vB2.getChildren().addAll(ch4, ch5, ch6);
        vB2.setStyle("-fx-background-color: pink");
        vB2.setMinWidth(50);
        vB2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        //Boton central
        Button button1 = new Button("Pizza Price Calculator");
        Font fuente1 = new Font("Times New Roman", 16);
        button1.setFont(fuente1);
        //En VBox3
        VBox vB3 = new VBox();
        vB3.getChildren().add(button1);
        vB3.setStyle("-fx-alignment: CENTER; -fx-background-color: pink");
        vB3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        vB3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        //Etiqueta del Footer
        Label bottom = new Label("Pizza Cost: $10.00");
        Font fuente2 = new Font("Times New Roman", 28);
        bottom.setFont(fuente2);
        bottom.setStyle("-fx-alignment: center; -fx-background-color: pink");
        bottom.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        bottom.setMinHeight(50);

        //Alineación de todos los elementos al centro de sus celdas
        BorderPane.setAlignment(head, Pos.CENTER);
        BorderPane.setAlignment(vB1, Pos.CENTER);
        BorderPane.setAlignment(vB3, Pos.CENTER);
        BorderPane.setAlignment(vB2, Pos.CENTER);
        BorderPane.setAlignment(bottom, Pos.CENTER);

        //Guardo todos los elementos en un BorderPane y los asigno a posiciones
        BorderPane borderPane1 = new BorderPane();
        borderPane1.setTop(head);
        borderPane1.setLeft(vB1);
        borderPane1.setCenter(vB3);
        borderPane1.setRight(vB2);
        borderPane1.setBottom(bottom);

        borderPane1.setPrefSize(500, 500);

        //Muestro la escena
        Scene scene1 = new Scene(borderPane1, 500, 300);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Ejercicio 2 - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}