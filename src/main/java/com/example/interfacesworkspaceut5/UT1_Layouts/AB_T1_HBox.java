package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.io.IOException;

public class AB_T1_HBox extends Application {

    @Override
    public void start(Stage stage1) throws IOException {
        /*
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
        */

        Button button1 = new Button("Click me 1");
        Button button2 = new Button("Click me 2");
        Button button3 = new Button("Click me 3");

        HBox hBox1 = new HBox();
        //hBox1.getChildren().add(button1);
        //hBox1.getChildren().add(button2);
        hBox1.getChildren().addAll(button1,button2,button3);

        Scene scene1 = new Scene(hBox1, 500, 500);
        //No hace falta crear el objeto Stage porque se lo estamos pasando ya creado en el Start
        stage1.setScene(scene1);
        stage1.show();
    }

    public static void main(String[] args) {
        launch();
    }
}