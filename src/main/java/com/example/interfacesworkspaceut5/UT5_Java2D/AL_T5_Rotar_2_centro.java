package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class AL_T5_Rotar_2_centro extends Application {

    double anguloFinal = 0;

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 500);

        double x0 = 50;
        double y0 = 50;
        double pivoteX = 300;
        double pivoteY = 325;
        double ancho = 200;
        double alto = 100;

        Circle circle1 = new Circle(pivoteX, pivoteY, 4);
        circle1.setFill(Color.TRANSPARENT);
        circle1.setStroke(Color.BLACK);
        Line line1 = new Line(pivoteX-6, pivoteY, pivoteX+6, pivoteY);
        Line line2 = new Line(pivoteX, pivoteY-6, pivoteX, pivoteY+6);
        Group centro = new Group(circle1, line1, line2);

        Rectangle rect1 = new Rectangle(x0,y0,ancho,alto); //x, y, width, height
        rect1.setFill(Color.LIMEGREEN);

        pane1.getChildren().addAll(rect1, centro);

        Rotate rotacion = new Rotate();
        rotacion.setPivotX(pivoteX);
        rotacion.setPivotY(pivoteY);
        rect1.getTransforms().add(rotacion);

        pane1.setOnMousePressed(e1 -> {
            pane1.setOnMouseDragged(e2->{
                double anguloPressed = Math.toDegrees(Math.atan2(e1.getSceneY()-pivoteY, e1.getSceneX()-pivoteX));
                double anguloDragged = Math.toDegrees(Math.atan2(e2.getSceneY()-pivoteY, e2.getSceneX()-pivoteX));
                double angulo = anguloDragged - anguloPressed + anguloFinal;
                rotacion.setAngle(angulo);

                pane1.setOnMouseReleased( e3 -> {
                    anguloFinal = angulo;
                });
            });
        });


        //Construyo la escena
        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
