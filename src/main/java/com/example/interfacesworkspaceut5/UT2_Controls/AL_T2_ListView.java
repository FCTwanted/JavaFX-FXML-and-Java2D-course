package com.example.interfacesworkspaceut5.UT2_Controls;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AL_T2_ListView extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        //Declaro ListView
        ListView <String> listView1 = new ListView<>();

        //Añado Items a la lista
        listView1.getItems().add("Inglés");
        listView1.getItems().add("Francés");
        listView1.getItems().add("Alemán");
        listView1.getItems().add("Italiano");
        listView1.getItems().add("Español");

        //Para hacer seleccion multiple
        listView1.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        //Guardo la lista en un HBox
        HBox hB1 = new HBox();
        hB1.getChildren().add(listView1);

        //Muestro la escena
        Scene scene1 = new Scene(hB1, 500, 300);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 ListView - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}