package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

public class AQ_T5_Metronomo extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        //Variable para saber en qué lado está
        AtomicBoolean estaIzq = new AtomicBoolean(true);

        //Defino el pane
        Pane pane1 = new Pane();
        Scene scene = new Scene(pane1, 500, 600);

        //Defino el polígono
        Polygon polygon = new Polygon(100,450, 200,50, 300,50, 400,450);
        polygon.setFill(Color.ORANGE);
        polygon.setStroke(Color.RED);
        polygon.setStrokeWidth(10);

        //Defino la aguja del metrónomo
        Rectangle rectangle = new Rectangle(247,100, 5, 300);
        rectangle.setFill(Color.DARKGREEN);
        //Círculo para la aguja del metrónomo
        Circle circle = new Circle(250, 350, 10, Color.DARKGREEN);

        //Defino el slider
        Slider slider1 = new Slider();
        slider1.setMax(180); //Valores MAX y MIN
        slider1.setMin(30);
        slider1.setLayoutX(100); //Posición del slider
        slider1.setLayoutY(500);
        slider1.setPrefWidth(300); //Ancho del slider
        slider1.setShowTickMarks(true); //Que muestre las marcas
        slider1.setShowTickLabels(true); //Que muestre los valores

        //TODO: Capturar evento del slider para cambiar la velocidad de la animación (no me daba tiempo profe)

        //Defino la rotación
        Rotate rotate = new Rotate(0, 250, 350);
        rotate.setAngle(350); //Empieza en el lado izq
        rectangle.getTransforms().add(rotate);

        //Defino el KeyFrame
        KeyFrame keyFrame = new KeyFrame(Duration.seconds(1), e -> {
            //Compruebo si está en el lado izq
            if (estaIzq.get()) {
                estaIzq.set(false); //Cambio el lado
                rotate.setAngle(10); //CAmbio el angulo
            } else {
                estaIzq.set(true);
                rotate.setAngle(350);
            }
        });

        //Defino la TimeLine
        Timeline timeline = new Timeline(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        //Añado elementos al Pane
        pane1.getChildren().addAll(polygon, slider1, circle, rectangle);

        //Muestro la escena
        stage.setTitle("DAM2 Examen 2ª evaluación - tipo B");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}