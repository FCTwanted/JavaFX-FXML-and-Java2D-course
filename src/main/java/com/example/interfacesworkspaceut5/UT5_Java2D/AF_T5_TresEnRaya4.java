package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.util.concurrent.atomic.AtomicInteger;

public class AF_T5_TresEnRaya4 extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 200, 200);
        Group[][] cruces = new Group[3][3];
        Circle[][] circulos = new Circle[3][3];
        Rectangle[][] cuadrados = new Rectangle[3][3];
        Integer[][] tablero = new Integer[3][3];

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
                Circle circle1 = new Circle();

                circle1.centerXProperty().bind(pane1.widthProperty().divide(6).multiply(i+(i+1)));
                circle1.centerYProperty().bind(pane1.heightProperty().divide(6).multiply(j+(j+1)));
                circle1.radiusProperty().bind(pane1.heightProperty().divide(6).subtract(15));
                circle1.setFill(null);
                circle1.setStroke(Color.BLUE);
                circle1.setStrokeWidth(5);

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

                //Añadir el circulo creado al array de circulos
                circulos[i][j] = circle1;
                Group lineas = new Group(lineX1, lineX2);
                cruces[i][j] = lineas;

            }
        }

        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                Rectangle rectangle = new Rectangle();

                rectangle.widthProperty().bind(pane1.widthProperty().divide(3).subtract(20));
                rectangle.heightProperty().bind(pane1.heightProperty().divide(3).subtract(20));

                rectangle.xProperty().bind(pane1.widthProperty().divide(3).multiply(x).add(10));
                rectangle.yProperty().bind(pane1.heightProperty().divide(3).multiply(y).add(10));

                rectangle.setFill(Color.TRANSPARENT);
                rectangle.setStroke(Color.TRANSPARENT);
                rectangle.setStrokeWidth(2);

                cuadrados[x][y] = rectangle;
                pane1.getChildren().add(rectangle);
            }
        }

        AtomicInteger turno = new AtomicInteger();
        //Añadir los eventos a los cuadrados
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                int finalX = x;
                int finalY = y;
                cuadrados[x][y].setOnMouseClicked(e -> {
                    if (turno.get() %2==0) {
                        pane1.getChildren().add(circulos[finalX][finalY]);
                        tablero[finalX][finalY] = 1;
                    } else {
                        pane1.getChildren().add(cruces[finalX][finalY]);
                        tablero[finalX][finalY] = 2;
                    }
                    turno.getAndIncrement();

                    // Comprobación de tres en raya
                    boolean ganador = false;

                    // Comprobar filas y columnas
                    for (int i = 0; i < 3; i++) {
                        if ((tablero[i][0] != null && tablero[i][0].equals(tablero[i][1]) && tablero[i][0].equals(tablero[i][2])) ||
                                (tablero[0][i] != null && tablero[0][i].equals(tablero[1][i]) && tablero[0][i].equals(tablero[2][i]))) {
                            ganador = true;
                            break;
                        }
                    }

                    // Comprobar diagonales
                    if (!ganador &&
                            ((tablero[0][0] != null && tablero[0][0].equals(tablero[1][1]) && tablero[0][0].equals(tablero[2][2])) ||
                                    (tablero[0][2] != null && tablero[0][2].equals(tablero[1][1]) && tablero[0][2].equals(tablero[2][0])))) {
                        ganador = true;
                    }


                    // Comprobar empate si no hay ganador
                    boolean empate = true;
                    if (!ganador) {
                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                if (tablero[i][j] == null) {
                                    empate = false;
                                    break;
                                }
                            }
                            if (!empate) break;
                        }
                    }

                    if (ganador) {
                        System.out.println("¡Ganador jugador " + (turno.get() % 2 == 0 ? 2 : 1) + "!");
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Winner");
                        alert.setHeaderText(null);
                        alert.setContentText("¡Tres en raya! \n " +
                                "Gana el jugador " + (turno.get() % 2 == 0 ? 2 : 1));
                        alert.showAndWait();

                        // Limpiar todos los nodos añadidos (cruces y círculos)
                        pane1.getChildren().removeIf(node -> node instanceof Circle || node instanceof Group);
                        // Resetear el tablero lógico
                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                tablero[i][j] = null;
                            }
                        }
                        // Reiniciar el turno
                        turno.set(0);

                    }else if (empate) {
                        System.out.println("¡Empate!");
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Draw");
                        alert.setHeaderText(null);
                        alert.setContentText("¡El juego ha terminado en empate!");
                        alert.showAndWait();

                        // Limpiar todos los nodos añadidos (cruces y círculos)
                        pane1.getChildren().removeIf(node -> node instanceof Circle || node instanceof Group);
                        // Resetear el tablero lógico
                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                tablero[i][j] = null;
                            }
                        }
                        // Reiniciar el turno
                        turno.set(0);
                    }
                });
            }
        }


        //Construyo la escena
        stage.setTitle("T5 TicTacToe - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
