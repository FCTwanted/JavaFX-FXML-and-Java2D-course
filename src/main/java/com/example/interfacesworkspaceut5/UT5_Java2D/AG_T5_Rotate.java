package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.concurrent.atomic.AtomicInteger;

public class AG_T5_Rotate extends Application {

    double posicionAnteriorSlider = 0;

    @Override
    public void start(Stage stage) throws Exception {
        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 600, 600);

        Slider slider1 = new Slider(0, 360, 0);
        slider1.setLayoutX(10);
        slider1.setLayoutY(10);
        slider1.setShowTickLabels(true); // Poner marquitas en el slider
        slider1.setShowTickMarks(true); // Numerar las marcas del slider
        slider1.setMajorTickUnit(30); // Cada cuánto se pone una marca
        slider1.setPrefSize(580, 0);

        Circle circle1 = new Circle(300, 300, 200);
        circle1.setStroke(Color.LIGHTGRAY);
        circle1.setFill(null);

        Circle circle2 = new Circle(100, 300, 25);
        circle2.setStroke(Color.BLACK);
        circle2.setFill(Color.BLACK);

        Button button1 = new Button("Rotar");
        // Alinear el botón abajo en el centro
        button1.setLayoutX(250);
        button1.setLayoutY(550);

        // Evento para el botón
        button1.setOnAction(event -> {
            Rotate rotate1 = new Rotate();
            rotate1.setPivotX(300);
            rotate1.setPivotY(300);
            circle2.getTransforms().add(rotate1);

            // Animar la rotación completa
            KeyValue keyValue1 = new KeyValue(rotate1.angleProperty(), 360); // Rotación de 360 grados
            KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(2), keyValue1);
            Timeline timeline1 = new Timeline(keyFrame1);

            // Sincronizar el slider con la rotación del círculo
            KeyValue keyValueSlider = new KeyValue(slider1.valueProperty(), 360); // Valor del slider de 0 a 360
            KeyFrame keyFrameSlider = new KeyFrame(Duration.seconds(6), keyValueSlider);
            Timeline timelineSlider = new Timeline(keyFrameSlider);

            // Reiniciar el slider y el ángulo del círculo tras completar la vuelta
            timeline1.setOnFinished(e -> {
                rotate1.setAngle(0);
                slider1.setValue(0);
            });

            // Ejecutar ambos timelines
            timeline1.play();
            timelineSlider.play();
        });

        // Evento para el slider
        slider1.setOnMouseDragged(event -> {
            Rotate rotate1 = new Rotate(); // Ángulo, PivotX, PivotY
            rotate1.setPivotX(300);
            rotate1.setPivotY(300);

            rotate1.setAngle(slider1.getValue() - posicionAnteriorSlider);
            circle2.getTransforms().add(rotate1);
            posicionAnteriorSlider = slider1.getValue();
        });

        pane1.getChildren().addAll(slider1, circle1, circle2, button1);

        // Construyo la escena
        stage.setTitle("T5 Rotación - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }

}
