package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class AK_UT3_Proceso extends Application {

    static int cont = 0;

    @Override
    public void start(Stage stage1) throws IOException {

        Button button1 = new Button("Activar proceso");
        Button button2 = new Button("Contador");
        Button button3 = new Button("Reset");
        Label label1 = new Label("Click me 3");
        Label label2 = new Label("0");
        ProgressIndicator pI1 = new ProgressIndicator();
        pI1.setVisible(false);

        VBox vBox1 = new VBox();
        vBox1.getChildren().addAll(button1,label1,button2,label2,pI1,button3);

        Scene scene1 = new Scene(vBox1, 500, 500);

        stage1.setScene(scene1);
        stage1.show();

        button1.setOnAction(actionEvent -> {
            label1.setText("Proceso 1 comenzado...");
            pI1.setVisible(true);
            Servicio_D servicio1 = new Servicio_D();
            servicio1.start();
            servicio1.setOnSucceeded(actionEvent2 -> {
                String string1 = servicio1.getValue();
                label1.setText(string1);
                pI1.setVisible(false);
            });
        });

        button2.setOnAction(actionEvent -> {
            cont++;
            label2.setText(String.valueOf(cont));
        });

        button3.setOnAction(actionEvent -> {
            cont = 0;
            label2.setText(String.valueOf(cont));
        });
    }

    public static void main(String[] args) {
        launch();
    }
}
