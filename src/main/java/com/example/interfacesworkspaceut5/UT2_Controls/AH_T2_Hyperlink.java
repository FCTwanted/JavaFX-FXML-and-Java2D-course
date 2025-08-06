package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AH_T2_Hyperlink extends Application {

    @Override
    public void start(Stage stage1) throws Exception {

        //Creación HiperVinculo
        Hyperlink hl1 = new Hyperlink("https://www.youtube.com/");

        //Lo meto en VBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(hl1);

        //Muestro la escena
        Scene scene1 = new Scene(vb1, 500, 500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 Hyperlink - Félix Corral Tejero");
        stage1.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
