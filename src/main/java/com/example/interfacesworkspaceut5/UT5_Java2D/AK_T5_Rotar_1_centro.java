package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class AK_T5_Rotar_1_centro extends Application {

    double anguloFinal = 0;

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 500);

        double x0 = 50;
        double y0 = 50;
        double ancho = 200;
        double alto = 100;
        double centerx = x0 + ancho/2;
        double centery = y0 + alto/2;

        Rectangle rect1 = new Rectangle(x0,y0,ancho,alto); //x, y, width, height

        pane1.setOnMousePressed(e1 -> {
            pane1.setOnMouseDragged(e2->{
                double anguloDragged = Math.toDegrees(Math.atan2(e2.getSceneY()-centery, e2.getSceneX()-centerx));
                double anguloPressed = Math.toDegrees(Math.atan2(e1.getSceneY()-centery, e1.getSceneX()-centerx));
                double angulo = anguloDragged - anguloPressed + anguloFinal;
                rect1.setRotate(angulo);

                pane1.setOnMouseReleased( e3 -> {
                    anguloFinal = angulo;
                });
            });
        });

        rect1.setFill(Color.YELLOW);
        pane1.getChildren().addAll(rect1);

        //Construyo la escena
        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
