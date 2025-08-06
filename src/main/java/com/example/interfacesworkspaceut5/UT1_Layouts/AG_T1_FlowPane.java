package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class AG_T1_FlowPane extends Application {

    public static void main(String[] args) {
    launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {

        FlowPane flowPane1 = new FlowPane();
        //For para generar 20 botones
        for(int i = 1; i < 21; i++) {
            Button button = new Button("Botón " + i);
            flowPane1.getChildren().add(button);

            //Como todos los botones se llaman igual, les vamos a poner un identificador para poder acceder a ellos
            button.setId("B" + i);
        }
        //para acceder a un botón específico:
        Button button7 = (Button)flowPane1.lookup("#B7");
        button7.setText("PRUEBA DE MODIFICACIÓN B7");

        Scene scene1 = new Scene(flowPane1);

        stage1.setScene(scene1);
        stage1.setTitle("T1 4. FlowPane - Félix Corral Tejero");
        stage1.show();
    }



}
