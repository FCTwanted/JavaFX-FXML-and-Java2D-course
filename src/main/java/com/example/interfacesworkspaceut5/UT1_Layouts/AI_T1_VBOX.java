package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
public class AI_T1_VBOX extends Application {

        @Override
        public void start(Stage stage1) throws IOException {

            Button button1=new Button("Botón 1");
            Button button2=new Button("Botón 2");
            Button button3=new Button("Botón 3");

            VBox vbox1=new VBox();
            vbox1.getChildren().addAll(button1,button2,button3);

            Scene scene1=new Scene(vbox1,500,500);

            stage1.setScene(scene1);
            stage1.show();

        }

        public static void main(String[] args) {
            launch();
        }

}
