package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class AA_T5_Circulo extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 500);

        /*
        Circle circle1 = new Circle(100, 100, 50);
        */
        Circle circle1 = new Circle(100, 100, 50);
        circle1.setStroke(Color.BLUE); circle1.setFill(null);

        circle1.setCenterX(100);
        circle1.setCenterY(100);
        circle1.setRadius(50);

        Circle circle2 = new Circle(100, 100, 50);
        circle2.centerXProperty().bind(pane1.widthProperty().divide(2));
        circle2.setStroke(Color.RED); circle2.setFill(null);

        Button button1 = new Button("Circulo 1 Azul");
        Button button2 = new Button("Circulo 2 Naranja");
        button2.setLayoutX(100);

        button1.setOnAction(e -> {
            circle1.setFill(Color.CYAN);
            circle2.setFill(null);
        });

        button2.setOnAction(e -> {
            circle2.setFill(Color.ORANGE);
            circle1.setFill(null);
        });

        pane1.getChildren().addAll(circle1, button1, circle2, button2);

        //Construyo la escena
        stage.setTitle("T5 Circle - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
