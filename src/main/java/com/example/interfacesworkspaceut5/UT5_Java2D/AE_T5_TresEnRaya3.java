package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class AE_T5_TresEnRaya3 extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 200, 200);

        Line line1 = new Line();
        Line line2 = new Line();
        Line line3 = new Line();
        Line line4 = new Line();

        line1.startXProperty().bind(pane1.layoutXProperty().add(10));
        line1.startYProperty().bind(pane1.heightProperty().divide(3));
        line1.endXProperty().bind(pane1.widthProperty().subtract(10));
        line1.endYProperty().bind(pane1.heightProperty().divide(3));
        line1.setStroke(Color.DARKGRAY);
        line1.setStrokeWidth(10);

        line2.startXProperty().bind(pane1.layoutXProperty().add(10));
        line2.startYProperty().bind(pane1.heightProperty().divide(3).multiply(2));
        line2.endXProperty().bind(pane1.widthProperty().subtract(10));
        line2.endYProperty().bind(pane1.heightProperty().divide(3).multiply(2));
        line2.setStroke(Color.DARKGRAY);
        line2.setStrokeWidth(10);

        line3.startXProperty().bind(pane1.widthProperty().divide(3));
        line3.startYProperty().bind(pane1.layoutYProperty().add(10));
        line3.endXProperty().bind(pane1.widthProperty().divide(3));
        line3.endYProperty().bind(pane1.heightProperty().subtract(10));
        line3.setStroke(Color.DARKGRAY);
        line3.setStrokeWidth(10);

        line4.startXProperty().bind(pane1.widthProperty().divide(3).multiply(2));
        line4.startYProperty().bind(pane1.layoutYProperty().add(10));
        line4.endXProperty().bind(pane1.widthProperty().divide(3).multiply(2));
        line4.endYProperty().bind(pane1.heightProperty().subtract(10));
        line4.setStroke(Color.DARKGRAY);
        line4.setStrokeWidth(10);

        pane1.getChildren().addAll(line1,line2,line3,line4);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Line lineX1 = new Line();
                Line lineX2 = new Line();

                lineX1.startXProperty().bind(pane1.widthProperty().divide(3).multiply(i).add(10));
                lineX1.startYProperty().bind(pane1.heightProperty().divide(3).multiply(j).add(10));
                lineX1.endXProperty().bind(pane1.widthProperty().divide(3).multiply(i + 1).subtract(10));
                lineX1.endYProperty().bind(pane1.heightProperty().divide(3).multiply(j + 1).subtract(10));
                lineX1.setStroke(Color.GREEN);
                lineX1.setStrokeWidth(5);

                lineX2.startXProperty().bind(pane1.widthProperty().divide(3).multiply(i).add(10));
                lineX2.startYProperty().bind(pane1.heightProperty().divide(3).multiply(j + 1).subtract(10));
                lineX2.endXProperty().bind(pane1.widthProperty().divide(3).multiply(i + 1).subtract(10));
                lineX2.endYProperty().bind(pane1.heightProperty().divide(3).multiply(j).add(10));
                lineX2.setStroke(Color.GREEN);
                lineX2.setStrokeWidth(5);

                pane1.getChildren().addAll(lineX1, lineX2);
            }
        }

        //Construyo la escena
        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
