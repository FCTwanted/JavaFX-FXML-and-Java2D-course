package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AD_T1_GridPane extends Application {

    public static void main(String[] args) {

        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Button button1 = new Button("Botón 1");
        Button button2 = new Button("Botón 2");
        Button button3 = new Button("Botón 3");
        Button button4 = new Button("Botón 4");
        Button button5 = new Button("Félix Corral Tejero");

        GridPane gridPane1 = new GridPane();
        //Primero columnas, segundo filas
        gridPane1.add(button1, 0, 0);
        gridPane1.add(button2, 1, 0);
        gridPane1.add(button3, 0, 2);
        gridPane1.add(button4, 2, 2);
        gridPane1.add(button5, 1, 3);

        gridPane1.setGridLinesVisible(true);//Bordes visibles
        //gridPane1.setHgap(50);
        //gridPane1.setVgap(5);
        //gridPane1.minHeight(2500);
        Scene scene1 = new Scene(gridPane1, 500, 500);
        primaryStage.setScene(scene1);

        primaryStage.show();
    }
}
