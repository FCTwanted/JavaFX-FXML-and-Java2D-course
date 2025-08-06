package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

public class AB_T5_Linea extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 200, 200);

        Line line2 = new Line();
        Line line3 = new Line();

        Line line1 = new Line();
        line1.startXProperty().bind(pane1.layoutXProperty().add(10));
        line1.startYProperty().bind(pane1.layoutYProperty().add(10));
        line1.endXProperty().bind(pane1.widthProperty().subtract(10));
        line1.endYProperty().bind(pane1.heightProperty().subtract(10));
        line1.setStroke(Color.GREEN);
        line1.setStrokeWidth(5);

        line2.startXProperty().bind(pane1.widthProperty().subtract(10));
        line2.startYProperty().bind(pane1.layoutYProperty().add(10));
        line2.endXProperty().bind(pane1.layoutXProperty().add(10));
        line2.endYProperty().bind(pane1.heightProperty().subtract(10));
        line2.setStroke(Color.BLUE);
        line2.setStrokeWidth(5);

        line3.startXProperty().bind(pane1.widthProperty().divide(2));
        line3.startYProperty().bind(pane1.layoutYProperty().add(10));
        line3.endXProperty().bind(pane1.widthProperty().divide(2));
        line3.endYProperty().bind(pane1.heightProperty().subtract(10));
        line3.setStroke(Color.RED);
        line3.setStrokeWidth(10);

        pane1.getChildren().addAll(line1,line2,line3);

        //Construyo la escena
        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
