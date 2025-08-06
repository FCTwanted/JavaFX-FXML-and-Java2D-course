package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class AC_T1_StackPane   extends Application {

    public void start(Stage stage1){

        Button button1=new Button("------------------------------------------------------> Este es el botón A");
        Button button2=new Button("----------------->Botón B");
        Button button3=new Button("C");

        StackPane stackPane1=new StackPane();
        stackPane1.getChildren().addAll(button1,button2,button3);

        Scene scene1=new Scene(stackPane1,500,500);

        stage1.setScene(scene1);
        stage1.show();

    }
    public static void main(String[] args) {
        launch();
    }
}
