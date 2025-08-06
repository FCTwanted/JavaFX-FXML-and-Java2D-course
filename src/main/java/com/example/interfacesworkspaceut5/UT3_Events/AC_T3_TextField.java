package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AC_T3_TextField extends Application {

    public static void main(String[] args) {launch(args);}

    @Override
    public void start(Stage stage1) throws Exception {

        //Creación button y label
        Label label1 = new Label("Pon tu nombre:");
        TextField textField1 = new TextField();
        textField1.setMaxWidth(200);
        Button button1 = new Button("Haz click aquí");
        Label label2 = new Label(); //Lo dejo vacío

        button1.setOnAction(e ->{
            label2.setText("Hola "+textField1.getText());
        });

        //Guardo elementos en un vBox
        VBox vb1 = new VBox();
        vb1.getChildren().add(label1);
        vb1.getChildren().add(textField1);
        vb1.getChildren().add(button1);
        vb1.getChildren().add(label2);

        //Construyo la escena
        Scene scene1=new Scene(vb1,500,500);
        stage1.setTitle("T3 TextField - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
