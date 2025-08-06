package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class AF_T3_Ejercicio1 extends Application {

    public static void main(String[] args) {
        launch(args);
    }
    static int price=10;
    @Override
    public void start(Stage stage1) {


        CheckBox check1=new CheckBox("Extra Chesse $1");
        CheckBox check2=new CheckBox("Pepperoni $2");
        CheckBox check3=new CheckBox("Sausage $3");

        VBox lista1=new VBox();
        lista1.getChildren().addAll(check1,check2,check3);


        CheckBox check4=new CheckBox("GreenPepper $4");
        CheckBox check5=new CheckBox("Onion $5");
        CheckBox check6=new CheckBox("Anchoives $6");

        HBox hBox1=new HBox();
        TextField textField1=new TextField("0");
        textField1.setDisable(true);
        textField1.setMaxWidth(50);
        CheckBox checkTip=new CheckBox("TIP: $");
        hBox1.getChildren().addAll(checkTip,textField1);

        VBox lista2=new VBox();
        lista2.getChildren().addAll(check4,check5,check6,hBox1);

        Button boton1=new Button("Pizza Price Calculator");

        Label label1=new Label("Pizza costs $10.");

        label1.setStyle("-fx-alignment: center;");
        Font font4=new Font("Times New Roman",20);
        label1.setFont(font4);

        BorderPane bpane1=new BorderPane();
        bpane1.setLeft(lista1);
        bpane1.setRight(lista2);
        bpane1.setCenter(boton1);
        Button buttonOrder=new Button("Order it");
        VBox vBoxOrder=new VBox();
        vBoxOrder.getChildren().addAll(label1,buttonOrder);
        vBoxOrder.setAlignment(Pos.CENTER);
        vBoxOrder.setSpacing(20);
        bpane1.setBottom(vBoxOrder);
        BorderPane.setAlignment(bpane1,Pos.CENTER);

        bpane1.setPadding(new Insets(20,0,20,0));
        bpane1.setStyle("-fx-background-color: pink;");

        checkTip.setOnAction(e->{textField1.setDisable(false);});
        boton1.setOnAction(e -> {
            int price = 10;
            boolean vacio = true;

            if (check1.isSelected()) { price += 1; vacio = false; }
            if (check2.isSelected()) { price += 2; vacio = false; }
            if (check3.isSelected()) { price += 3; vacio = false; }
            if (check4.isSelected()) { price += 4; vacio = false; }
            if (check5.isSelected()) { price += 5; vacio = false; }
            if (check6.isSelected()) { price += 6; vacio = false; }

            if (textField1.getText() != null && !textField1.getText().isEmpty()) {
                int tip = Integer.parseInt(textField1.getText());
                if (checkTip.isSelected()) {
                    price += tip;
                }
            }

            if (!vacio) {
                label1.setText("Pizza cost " + price + "$");
            } else {
                label1.setText("Please add some ingredients");
            }
        });


        Scene scene1=new Scene(bpane1,500,300);
        stage1.setTitle("T3 Ejercicio Pizza - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();

        buttonOrder.setOnAction(e -> {
            Label orderReceived = new Label("Order Received! Please wait.");
            orderReceived.setStyle("-fx-alignment: center");

            Button buttonBack = new Button("Go Back");
            buttonBack.setStyle("-fx-alignment: center");

            BorderPane.setAlignment(orderReceived, Pos.CENTER);
            BorderPane.setAlignment(buttonBack, Pos.BOTTOM_CENTER);
            BorderPane borderPane2 = new BorderPane();
            borderPane2.setCenter(orderReceived);
            borderPane2.setBottom(buttonBack);


            buttonBack.setOnAction(f -> {
                stage1.setScene(scene1);
                stage1.show();
            });

            Scene scene2=new Scene(borderPane2,500,300);
            stage1.setScene(scene2);
            stage1.show();

        });

    }
}