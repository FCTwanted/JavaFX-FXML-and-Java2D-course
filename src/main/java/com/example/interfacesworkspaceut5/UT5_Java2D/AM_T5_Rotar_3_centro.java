package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class AM_T5_Rotar_3_centro extends Application {

    double anguloFinal = 0;
    List<Rectangle> rectSeleccionados = new ArrayList<>();
    boolean enRotacion = false;
    boolean enArrastre = false;
    double offsetX, offsetY;

    @Override
    public void start(Stage stage) {
        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 500);

        double ancho = 200, alto = 100;
        double x0 = 50, y0 = 50;
        double x1 = 325, y1 = 100;
        double x2 = 70, y2 = 300;

        Rectangle rect1 = new Rectangle(x0, y0, ancho, alto);
        rect1.setFill(Color.YELLOW);

        Rectangle rect2 = new Rectangle(x1, y1, alto, ancho);
        rect2.setFill(Color.RED);

        Rectangle rect3 = new Rectangle(x2, y2, ancho, alto);
        rect3.setFill(Color.GREEN);

        Rectangle[] rects = {rect1, rect2, rect3};
        pane1.getChildren().addAll(rects);

        //Para seleccionar
        for (Rectangle rect : rects) {
            rect.setOnMouseClicked(e -> {
                if (!rectSeleccionados.contains(rect)) {
                    rectSeleccionados.add(rect);
                    rect.setStroke(Color.BLACK);
                    rect.getStrokeDashArray().addAll(5.0, 5.0);
                } else {
                    rectSeleccionados.remove(rect);
                    rect.setStroke(Color.TRANSPARENT);
                    rect.getStrokeDashArray().clear();
                }
                e.consume();
            });
        }

        //Para deseleccionar
        pane1.setOnMouseClicked(e -> {
            for (Rectangle rect : rectSeleccionados) {
                rect.setStroke(Color.TRANSPARENT);
                rect.getStrokeDashArray().clear();
            }
            rectSeleccionados.clear();
        });

        //Arrastro los rectángulos seleccionados
        for (Rectangle rect : rects) {
            rect.setOnMousePressed(e1 -> {
                if (enRotacion) return;
                if (rectSeleccionados.contains(rect)) {
                    enArrastre = true; // Se está arrastrando
                    offsetX = e1.getSceneX() - rect.getLayoutX();
                    offsetY = e1.getSceneY() - rect.getLayoutY();
                }
            });
            rect.setOnMouseDragged(e2 -> {
                if (enRotacion) return;
                double deltaX = e2.getSceneX() - offsetX;
                double deltaY = e2.getSceneY() - offsetY;
                for (Rectangle selectedRect : rectSeleccionados) {
                    selectedRect.setLayoutX(deltaX);
                    selectedRect.setLayoutY(deltaY);
                }
            });
            rect.setOnMouseReleased(e3 -> {
                enArrastre = false; // Se dejó de arrastrar
            });
        }

        //Rotar los rectángulos seleccionados
        pane1.setOnMousePressed(e1 -> {
            if (!rectSeleccionados.isEmpty() && !pane1.getChildren().contains(e1.getTarget()) && !enArrastre) {
                enRotacion = true;
                double centerx = scene1.getWidth() / 2;
                double centery = scene1.getHeight() / 2;

                pane1.setOnMouseDragged(e2 -> {
                    //No roto si estoy arrastrando
                    if (enArrastre) return;

                    double anguloDragged = Math.toDegrees(Math.atan2(e2.getSceneY() - centery, e2.getSceneX() - centerx));
                    double anguloPressed = Math.toDegrees(Math.atan2(e1.getSceneY() - centery, e1.getSceneX() - centerx));
                    double angulo = anguloDragged - anguloPressed + anguloFinal;

                    for (Rectangle rect : rectSeleccionados) {
                        rect.setRotate(angulo);
                    }
                });

                pane1.setOnMouseReleased(e3 -> {
                    anguloFinal = rectSeleccionados.isEmpty() ? anguloFinal : rectSeleccionados.get(0).getRotate();
                    enRotacion = false;
                });
            }
        });

        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}