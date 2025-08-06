package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.util.Calendar;

public class AN_T5_Reloj extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        StackPane stackPane = new StackPane();

        Circle circle1contorno = new Circle(230);
        circle1contorno.setFill(Color.WHITESMOKE);
        circle1contorno.setStroke(Color.BLACK);
        circle1contorno.setStrokeWidth(20);

        stackPane.getChildren().add(circle1contorno);

        Text text3 = new Text("3");
        Text text6 = new Text("6");
        Text text9 = new Text("9");
        Text text12 = new Text("12");
        text3.setStyle("-fx-font-size: 30pt; -fx-font-weight: bold;");
        text6.setStyle("-fx-font-size: 30pt; -fx-font-weight: bold;");
        text9.setStyle("-fx-font-size: 30pt; -fx-font-weight: bold;");
        text12.setStyle("-fx-font-size: 30pt; -fx-font-weight: bold;");
        stackPane.getChildren().addAll(text3, text6, text9, text12);

        text3.setTranslateX(150);
        text9.setTranslateX(-150);
        text6.setTranslateY(150);
        text12.setTranslateY(-150);

        Rectangle[] rectangle1marcasHora = new Rectangle[12];
        for (int i = 0; i < 12; i++) {
            rectangle1marcasHora[i] = new Rectangle(20, 5, Color.BLACK);
            rectangle1marcasHora[i].setTranslateX(190 * Math.cos(Math.toRadians(i * 30)));
            rectangle1marcasHora[i].setTranslateY(190 * Math.sin(Math.toRadians(i * 30)));
            rectangle1marcasHora[i].setRotate(i * 30);
        }
        stackPane.getChildren().addAll(rectangle1marcasHora);

        Rectangle[] rectangle2marcasSecs = new Rectangle[60];
        for (int i = 0; i < 60; i++) {
            rectangle2marcasSecs[i] = new Rectangle(10, 2, Color.BLACK);
            rectangle2marcasSecs[i].setTranslateX(190 * Math.cos(Math.toRadians(i * 6)));
            rectangle2marcasSecs[i].setTranslateY(190 * Math.sin(Math.toRadians(i * 6)));
            rectangle2marcasSecs[i].setRotate(i * 6);

            if (i % 5 != 0) {
                stackPane.getChildren().add(rectangle2marcasSecs[i]);
            }
        }

        //Manecillas
        Pane pane = new Pane();
        Rectangle rectangle3manecillaSecs = new Rectangle(240 - 5.0 / 2, 50, 5, 250);
        rectangle3manecillaSecs.setFill(Color.CRIMSON);
        rectangle3manecillaSecs.setArcHeight(5);
        rectangle3manecillaSecs.setArcWidth(5);

        Rectangle rectangle4manecillaMinutos = new Rectangle(239 - 5.0 / 2, 100, 7, 180);
        rectangle4manecillaMinutos.setFill(Color.BLACK);
        rectangle4manecillaMinutos.setArcHeight(5);
        rectangle4manecillaMinutos.setArcWidth(5);

        Rectangle rectangle5manecillaHoras = new Rectangle(238 - 5.0 / 2, 150, 10, 130);
        rectangle5manecillaHoras.setFill(Color.BLACK);
        rectangle5manecillaHoras.setArcHeight(5);
        rectangle5manecillaHoras.setArcWidth(5);

        pane.getChildren().addAll(rectangle3manecillaSecs, rectangle4manecillaMinutos, rectangle5manecillaHoras);

        Group group = new Group(stackPane, pane);
        Scene scene = new Scene(group, Color.TRANSPARENT);

        Circle circuloCrimson = new Circle(240, 240, 10, Color.CRIMSON);
        Circle circuloNegro = new Circle(240, 240, 5, Color.BLACK);
        pane.getChildren().add(circuloCrimson);
        pane.getChildren().add(circuloNegro);

        circuloNegro.setOnMouseClicked(e -> {
            stage.close();
        });

        //Rotaciones de las manecillas
        Rotate rotateSecs = new Rotate(0, 240, 240);
        Rotate rotateMinutos = new Rotate(0, 240, 240);
        Rotate rotateHoras = new Rotate(0, 240, 240);

        rectangle3manecillaSecs.getTransforms().add(rotateSecs);
        rectangle4manecillaMinutos.getTransforms().add(rotateMinutos);
        rectangle5manecillaHoras.getTransforms().add(rotateHoras);

        //Inicializar las manecillas con la hora actual
        Calendar calendario = Calendar.getInstance();
        int segundos = calendario.get(Calendar.SECOND);
        int minutos = calendario.get(Calendar.MINUTE);
        int horas = calendario.get(Calendar.HOUR);

        rotateSecs.setAngle(segundos * 6);
        rotateMinutos.setAngle(minutos * 6);
        rotateHoras.setAngle(horas * 30 + minutos * 0.5);

        //Actualizar las manecillas cada segundo
        KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(1), e -> {
            Calendar cal = Calendar.getInstance();
            int sec = cal.get(Calendar.SECOND);
            int min = cal.get(Calendar.MINUTE);
            int hr = cal.get(Calendar.HOUR);

            rotateSecs.setAngle(sec * 6);
            rotateMinutos.setAngle(min * 6);
            rotateHoras.setAngle(hr * 30 + min * 0.5);
        });

        Timeline timeline1 = new Timeline(keyFrame1);
        timeline1.setCycleCount(Timeline.INDEFINITE);
        timeline1.play();

        stage.setTitle("T5 Reloj - Félix Corral Tejero");
        stage.setScene(scene);
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}