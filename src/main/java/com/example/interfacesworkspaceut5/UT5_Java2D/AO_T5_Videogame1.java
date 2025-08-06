package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AO_T5_Videogame1 extends Application {

    //Variables para controlar la posición del coche
    private double xPosition = 310;
    private double yPosition = 200;

    @Override
    public void start(Stage stage) {
        Pane pane = new Pane();

        //Carretera
        Polygon road = new Polygon(100, 400, 200, 200, 400, 200, 500, 400);
        road.setFill(Color.LIGHTGRAY);

        Line line = new Line(300, 400, 300, 200);
        line.setStrokeWidth(8);
        line.setStroke(Color.WHITE);
        line.getStrokeDashArray().addAll(50d, 30d);

        //Imagen del coche
        Image image1 = new Image("car-running.gif");
        Image image2 = new Image("car-trick.gif");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitWidth(150);
        imageView1.setPreserveRatio(true);
        imageView1.setLayoutX(xPosition);
        imageView1.setLayoutY(yPosition);

        //Carretera animada
        KeyValue keyValue1 = new KeyValue(line.strokeDashOffsetProperty(), 50);
        KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(0.150), keyValue1);
        Timeline lineTimeline = new Timeline(keyFrame1);
        lineTimeline.setCycleCount(Timeline.INDEFINITE);
        lineTimeline.play();

        pane.getChildren().addAll(road, line, imageView1);

        Scene scene = new Scene(pane, 600, 400);
        stage.setTitle("Outrun Intro");
        stage.setScene(scene);
        stage.show();

        //Teclas presionadas
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case W: yPosition -= 10; break;
                case S: yPosition += 10; break;
                case A: xPosition -= 10; break;
                case D: xPosition += 10; break;
                case SPACE:
                    imageView1.setImage(image2);

                    Timeline revertTimeline = new Timeline(
                            new KeyFrame(Duration.seconds(1), e -> imageView1.setImage(image1))
                    );
                    revertTimeline.play();
                    break;
            }
            //Actualizar la posición del coche
            imageView1.setLayoutX(xPosition);
            imageView1.setLayoutY(yPosition);
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}