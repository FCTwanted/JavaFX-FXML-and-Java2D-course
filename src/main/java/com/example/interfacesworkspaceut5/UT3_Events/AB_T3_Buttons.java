package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AB_T3_Buttons extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    static int cont=0;

    @Override
    public void start(Stage stage1) {

        Button boton1=new Button("+1!");
        Button boton2=new Button("Reset!");
        Label label1=new Label();

        boton1.setMinSize(50,50);
        boton2.setMinSize(50,50);

        boton1.setOnAction(e -> {
            cont++;
            label1.setText(String.valueOf(cont));
        });
        boton2.setOnAction(e2 -> {
            cont=0;
            label1.setText(String.valueOf(cont));
        });

        VBox vBox1=new VBox();
        vBox1.getChildren().addAll(boton1,boton2,label1);
        vBox1.setAlignment(Pos.CENTER);
        vBox1.setSpacing(10);

        Scene scene1=new Scene(vBox1,200,200);
        stage1.setScene(scene1);
        stage1.setTitle("T03_BOTON");
        stage1.show();
    }

}
