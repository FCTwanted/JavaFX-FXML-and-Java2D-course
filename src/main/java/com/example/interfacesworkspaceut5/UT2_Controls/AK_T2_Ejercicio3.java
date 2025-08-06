package com.example.interfacesworkspaceut5.UT2_Controls;


import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.stage.Stage;

public class AK_T2_Ejercicio3 extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        //Fuentes
        Font fontHeader = new Font("Arial", 24);
        Font fontBody = new Font("Arial", 14);
        Font fontItalic =  Font.font("Arial", FontPosture.ITALIC, 12);

        //Primero declaro los elementos por orden:
        //Fila1
        Label label1 = new Label("Welcome! Please sign in.");
        label1.setStyle("-fx-alignment: center;");
        label1.setFont(fontHeader);
        label1.setAlignment(Pos.CENTER);

        //Fila2
        Label label2 = new Label("Username: ");
        label2.setFont(fontBody);
        label2.setAlignment(Pos.CENTER_RIGHT);
        TextField tf1 = new TextField();
        tf1.setMinWidth(200);

        //Fila3
        Label label3 = new Label("Password: ");
        label3.setFont(fontBody);
        label3.setAlignment(Pos.CENTER_RIGHT);
        PasswordField pf1 = new PasswordField();
        pf1.setText("contraseña");
        pf1.setMinWidth(200);

        //Fila4
        Label label4 = new Label("Show password characters?");
        label4.setFont(fontItalic);
        CheckBox ch1 = new CheckBox();
        HBox hBox1 = new HBox();
        hBox1.getChildren().addAll(label4, ch1);
        hBox1.setAlignment(Pos.CENTER_RIGHT);
        hBox1.setSpacing(5);

        //Fila5
        Button bt1 = new Button("Sign in");
        bt1.setDisable(true);
        HBox hBox2 = new HBox();
        hBox2.getChildren().add(bt1);
        hBox2.setAlignment(Pos.CENTER_RIGHT);
        hBox2.setSpacing(5);

        //Para al cuerpo de la interfaz, declaro un VBox:
        VBox vBox = new VBox(); //(Añade elementos de arriba a abajo)

        //Todo lo que no es la cabecera, lo construyo en un GridPane:
        GridPane gridPane1 = new GridPane();
        //Primero columnas, segundo filas
        gridPane1.add(label1, 0, 0);
        gridPane1.add(label2, 0, 1);
        gridPane1.add(tf1, 1, 1);
        gridPane1.add(label3, 0, 2);
        gridPane1.add(pf1, 1, 2);
        gridPane1.add(hBox1, 1, 3);
        gridPane1.add(hBox2, 1, 4);

        gridPane1.setHgap(25);
        gridPane1.setVgap(25);
        gridPane1.minHeight(250);
        gridPane1.setAlignment(Pos.CENTER);

        //Le paso al VBox el Header y el Grid
        vBox.getChildren().addAll(label1, gridPane1);
        vBox.setSpacing(25);
        vBox.setAlignment(Pos.CENTER);

        //Muestro la escena
        Scene scene1 = new Scene(vBox, 500, 300);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Ejercicio 3: login - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}