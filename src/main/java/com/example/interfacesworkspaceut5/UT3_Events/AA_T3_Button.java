package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AA_T3_Button extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        //Creación button y label
        Button button1 = new Button("Haz click aquí");
        Label label1 = new Label(); //Lo dejo vacío

        //Estructura para definir un evento
        /*
        button1.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                label1.setText("Has hecho click ;P");

            }
        });*/

        button1.setOnAction(e ->{
            label1.setText("Has hecho click ;P");
        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(button1);
        vb1.getChildren().add(label1);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 Button D - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
