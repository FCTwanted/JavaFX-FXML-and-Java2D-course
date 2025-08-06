package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicInteger;

public class AP_T5_Videogame2 extends Application {

    //Variables para controlar la posición del coche
    private double xPosition = 340;
    private double yPosition = 310;

    //Variables de estado del juego
    private boolean isPaused = false;
    private boolean isGameOver = false;
    private boolean isPowerup = false;
    private AtomicInteger score;
    private Label labelScore;
    private Label labelSalida;
    private ImageView imageView2;
    private ImageView imageView3;
    private ImageView imageView4;
    private Timeline timeline;
    private Timeline timeline2;
    private Timeline timeline3;
    private Timeline timeline4;
    private Timeline scoreTimeline;
    private Timeline progressTimeline;
    private Line line1;
    private ProgressBar progressBar;
    private boolean collisionActive = false;
    private PauseTransition powerupDuration;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {
        //Creo el pane principal y la escena
        Pane pane = new Pane();
        pane.setClip(null); // Eliminar el recorte para permitir que las imágenes se muevan más allá del panel
        Scene scene = new Scene(pane, 600, 400);

        //Creo los elementos gráficos del juego
        Polygon carretera = new Polygon(100, 400, 200, 200, 400, 200, 500, 400);
        carretera.setFill(Color.GREY);

        line1 = new Line(300, 400, 300, 200);
        line1.setStroke(Color.WHITE);
        line1.setStyle("-fx-background-color: white");
        line1.setStrokeWidth(8);
        line1.getStrokeDashArray().addAll(50d, 30d);

        Image image1 = new Image("car-running.gif");
        Image image1Trick = new Image("car-trick.gif");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitWidth(75);
        imageView1.setPreserveRatio(true);
        imageView1.setLayoutX(xPosition);
        imageView1.setLayoutY(yPosition);

        Rectangle cielo = new Rectangle(0, 0, 600, 200);
        Stop[] stops = new Stop[]{new Stop(0, Color.BLUE), new Stop(1, Color.LIGHTBLUE)};
        LinearGradient linearGradient1 = new LinearGradient(1, 0, 0, 0, true, CycleMethod.NO_CYCLE, stops);
        cielo.setFill(linearGradient1);

        Polygon cesped1 = new Polygon(0, 200, 200, 200, 100, 400, 0, 400);
        cesped1.setFill(Color.GREEN);
        Polygon cesped2 = new Polygon(400, 200, 600, 200, 600, 400, 500, 400);
        cesped2.setFill(Color.GREEN);

        Circle sol = new Circle(50, Color.YELLOW);
        sol.setCenterX(100);
        sol.setCenterY(100);

        //Inicializo puntuación y etiquetas
        score = new AtomicInteger();
        labelScore = new Label("SCORE: " + score);
        labelScore.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: red;");
        labelScore.setLayoutX(425);
        labelScore.setLayoutY(10);

        //Timeline para la puntuación
        scoreTimeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    if (!isGameOver) {
                        score.addAndGet(100);
                        labelScore.setText("SCORE: " + score);
                    }
                }));
        scoreTimeline.setCycleCount(Timeline.INDEFINITE);

        labelSalida = new Label("CLICK");
        labelSalida.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white;");
        labelSalida.setLayoutX(225);
        labelSalida.setLayoutY(50);

        progressBar = new ProgressBar(1.0);
        progressBar.setLayoutX(450);
        progressBar.setLayoutY(50);

        Button botonPause = new Button("Pause");
        botonPause.setLayoutX(450);
        botonPause.setLayoutY(75);

        //Inicializo obstáculos y el power-up
        imageView2 = new ImageView(getRandomObstacleImage());
        imageView2.setFitWidth(40);
        imageView2.setPreserveRatio(true);
        imageView2.setLayoutX(225);
        imageView2.setLayoutY(-imageView2.getFitHeight());

        imageView3 = new ImageView(getRandomObstacleImage());
        imageView3.setFitWidth(50);
        imageView3.setPreserveRatio(true);
        imageView3.setLayoutX(350);
        imageView3.setLayoutY(-imageView3.getFitHeight());

        Image pikaImg = new Image("pikachu.gif");
        imageView4 = new ImageView(pikaImg);
        imageView4.setFitWidth(50);
        imageView4.setPreserveRatio(true);
        imageView4.setLayoutX(275);
        imageView4.setLayoutY(-imageView3.getFitHeight());

        //Añado elementos al Pane
        pane.getChildren().addAll(carretera, line1, imageView2, imageView3, imageView4, cielo, cesped1, cesped2, imageView1, sol, labelScore, progressBar, labelSalida, botonPause);

        //Configuro las animaciones
        KeyValue keyValue = new KeyValue(line1.strokeDashOffsetProperty(), 80);
        KeyFrame keyFrame = new KeyFrame(Duration.seconds(0.500), keyValue);
        timeline = new Timeline(keyFrame);
        timeline.setCycleCount(Timeline.INDEFINITE);

        KeyValue keyValue2 = new KeyValue(imageView2.layoutYProperty(), 400 + imageView2.getFitHeight());
        KeyFrame keyFrame2 = new KeyFrame(Duration.seconds(3), keyValue2);
        timeline2 = new Timeline(keyFrame2);
        timeline2.setCycleCount(1);
        timeline2.setOnFinished(event -> {
            PauseTransition pause = new PauseTransition(Duration.seconds(3));
            pause.setOnFinished(e -> {
                imageView2.setLayoutY(-imageView2.getFitHeight());
                timeline2.playFromStart();
            });
            pause.play();
        });

        KeyValue keyValue3 = new KeyValue(imageView3.layoutYProperty(), 400 + imageView3.getFitHeight());
        KeyFrame keyFrame3 = new KeyFrame(Duration.seconds(3), keyValue3);
        timeline3 = new Timeline(keyFrame3);
        timeline3.setCycleCount(1);
        timeline3.setOnFinished(event -> {
            PauseTransition pause = new PauseTransition(Duration.seconds(5));
            pause.setOnFinished(e -> {
                imageView3.setLayoutY(-imageView3.getFitHeight());
                timeline3.playFromStart();
            });
            pause.play();
        });

        //Restraso la animación del power-up 30 segundos
        PauseTransition delayPowerup = new PauseTransition(Duration.seconds(30));
        delayPowerup.setOnFinished(event -> {
            if (!isPowerup) {
                KeyValue keyValue4 = new KeyValue(imageView4.layoutYProperty(), 400 + imageView4.getFitHeight());
                KeyFrame keyFrame4 = new KeyFrame(Duration.seconds(3), keyValue4);
                timeline4 = new Timeline(keyFrame4);
                timeline4.setCycleCount(1);
                timeline4.setOnFinished(e -> {
                    PauseTransition pause = new PauseTransition(Duration.seconds(5));
                    pause.setOnFinished(e2 -> {
                        imageView4.setLayoutY(-imageView4.getFitHeight());
                        timeline4.playFromStart();
                    });
                    pause.play();
                });
                timeline4.play();
            }
        });

        //Creo una pausa de 3 segundos desde la salida del primer coche
        PauseTransition delay = new PauseTransition(Duration.seconds(3));
        delay.setOnFinished(event -> {
            timeline2.play();
            PauseTransition delay2 = new PauseTransition(Duration.seconds(3));
            delay2.setOnFinished(e2 -> {
                timeline3.play();
            });
            delay2.play();
        });

        //Verifico colisiones
        AnimationTimer collisionChecker = new AnimationTimer() {
            @Override
            public void handle(long now) {
                checkCollision(imageView1, imageView2, imageView3, pane, timeline, timeline2, timeline3, scoreTimeline, labelSalida);
            }
        };
        collisionChecker.start();

        //Manejo de eventos de teclado
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case W: yPosition -= 10; break;
                case S: yPosition += 10; break;
                case A: xPosition -= 10; break;
                case D: xPosition += 10; break;
                case E:
                    if (!isPowerup) {
                        imageView1.setImage(image1Trick);

                        Timeline revertTimeline = new Timeline(
                                new KeyFrame(Duration.seconds(1), e -> imageView1.setImage(image1))
                        );
                        revertTimeline.play();
                        break;
                    } else {
                        break;
                    }
            }
            //Actualizar la posición del coche
            imageView1.setLayoutX(xPosition);
            imageView1.setLayoutY(yPosition);
        });

        //Manejo del botón de pausa
        botonPause.setOnAction(event -> {
            if (isPaused) {
                timeline.play();
                timeline2.play();
                timeline3.play();
                delay.play();
                scoreTimeline.play();
                botonPause.setText("Pause");
            } else {
                timeline.pause();
                timeline2.pause();
                timeline3.pause();
                delay.pause();
                scoreTimeline.pause();
                botonPause.setText("Play");
            }
            isPaused = !isPaused;
        });

        //Manejo del clic del ratón para iniciar el juego
        pane.setOnMouseClicked(event -> {
            if (isGameOver) {
                restartGame(pane, progressBar);
            } else {
                labelSalida.setText(" 3...");
                PauseTransition pause1 = new PauseTransition(Duration.seconds(1));
                pause1.setOnFinished(e -> {
                    labelSalida.setText(" 2...");
                    PauseTransition pause2 = new PauseTransition(Duration.seconds(1));
                    pause2.setOnFinished(e2 -> {
                        labelSalida.setText(" 1...");
                        PauseTransition pause3 = new PauseTransition(Duration.seconds(1));
                        pause3.setOnFinished(e3 -> {
                            labelSalida.setText("  GO");
                            timeline.play();
                            delay.play();
                            powerupAppear();
                            scoreTimeline.play();
                        });
                        pause3.play();
                    });
                    pause2.play();
                });
                pause1.play();
            }
        });

        //Configuración de la ventana principal
        primaryStage.setTitle("Paralelogramo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //Método para verificar colisiones
    private void checkCollision(ImageView imageView1, ImageView imageView2, ImageView imageView3, Pane pane,
                                Timeline timeline, Timeline timeline2, Timeline timeline3,
                                Timeline scoreTimeline, Label labelSalida) {

        Bounds miCarBounds = imageView1.getBoundsInParent();
        Bounds obs1Bounds = imageView2.getBoundsInParent();
        Bounds obs2Bounds = imageView3.getBoundsInParent();

        Bounds miCarBound = new BoundingBox(
                miCarBounds.getMinX() + 10,
                miCarBounds.getMinY() + 10,
                miCarBounds.getWidth() - 20,
                miCarBounds.getHeight() - 20
        );

        Bounds obs1Bound = new BoundingBox(
                obs1Bounds.getMinX() + 10,
                obs1Bounds.getMinY() + 10,
                obs1Bounds.getWidth() - 20,
                obs1Bounds.getHeight() - 20
        );

        Bounds obs2Bound = new BoundingBox(
                obs2Bounds.getMinX() + 10,
                obs2Bounds.getMinY() + 10,
                obs2Bounds.getWidth() - 20,
                obs2Bounds.getHeight() - 20
        );


        //Colisión con el power-up
        if (!isPowerup && miCarBound.intersects(imageView4.getBoundsInParent())) {
            isPowerup = true;
            imageView1.setImage(new Image("pikar.gif"));
            imageView4.setVisible(false);
            if (timeline4 != null) timeline4.stop();

            powerupDuration = new PauseTransition(Duration.seconds(5));
            powerupDuration.setOnFinished(event -> {
                isPowerup = false;
                imageView1.setImage(new Image("car-running.gif"));
                imageView4.setVisible(true);
                imageView4.setLayoutY(-imageView4.getFitHeight());
                powerupAppear();
            });
            powerupDuration.play();
        }

        //Colisión con obstáculos
        boolean collideObstacle = miCarBound.intersects(obs1Bound)
                || miCarBound.intersects(obs2Bound);

        if (collideObstacle) {
            if (!collisionActive) {
                collisionActive = true;
                if (isPowerup) {
                    isPowerup = false;
                    imageView1.setImage(new Image("car-running.gif"));
                    if (powerupDuration != null) {
                        powerupDuration.stop();
                    }
                    imageView4.setVisible(true);
                    imageView4.setLayoutY(-imageView4.getFitHeight());
                    powerupAppear(); // Programar nueva aparición de power-up
                } else {
                    double newHealth = progressBar.getProgress() - 0.2;
                    if (newHealth < 0) newHealth = 0;
                    progressBar.setProgress(newHealth);

                    if (newHealth <= 0) {
                        stopGame(pane, timeline, timeline2, timeline3, scoreTimeline, progressTimeline, labelSalida,
                                imageView1, imageView2, imageView3);
                    }
                }
            }
        } else {
            collisionActive = false;
        }
    }

    //Método para detener el juego
    private void stopGame(Pane pane, Timeline timeline, Timeline timeline2, Timeline timeline3, Timeline scoreTimeline, Timeline progressTimeline, Label labelSalida, ImageView imageView1, ImageView imageView2, ImageView imageView3) {
        isGameOver = true;
        timeline.stop();
        timeline2.stop();
        timeline3.stop();
        scoreTimeline.stop();
        pane.getChildren().removeAll(imageView1, imageView2, imageView3);
        labelSalida.setText("GAME OVER");
        labelSalida.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: red;");
    }

    //Método para reiniciar el juego
    private void restartGame(Pane pane, ProgressBar progressBar) {
        isGameOver = false;
        isPowerup = false;
        score.set(0);
        labelScore.setText("SCORE: " + score);
        labelSalida.setText("CLICK");
        labelSalida.setStyle("-fx-font-size: 48px; -fx-font-weight: bold; -fx-text-fill: white;");
        this.progressBar.setProgress(1.0);

        Image image1 = new Image("car-running.gif");
        Image image1Trick = new Image("car-trick.gif");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitWidth(75);
        imageView1.setPreserveRatio(true);
        imageView1.setLayoutX(xPosition);
        imageView1.setLayoutY(yPosition);

        imageView2 = new ImageView(getRandomObstacleImage());
        imageView2.setFitWidth(50);
        imageView2.setPreserveRatio(true);
        imageView2.setLayoutX(225);
        imageView2.setLayoutY(-imageView2.getFitHeight());

        imageView3 = new ImageView(getRandomObstacleImage());
        imageView3.setFitWidth(40);
        imageView3.setPreserveRatio(true);
        imageView3.setLayoutX(350);
        imageView3.setLayoutY(-imageView3.getFitHeight());

        imageView4.setVisible(true);
        imageView4.setLayoutY(-imageView4.getFitHeight());

        pane.getChildren().addAll(imageView1, imageView2, imageView3, imageView4);

        //Reinicializo los timelines
        timeline.playFromStart();
        timeline2.playFromStart();
        timeline3.playFromStart();
        scoreTimeline.playFromStart();
        progressTimeline.playFromStart();
    }

    //Método para obtener una imagen de obstáculo aleatoria
    private Image getRandomObstacleImage() {
        String[] obstacleImages = {"obstacle2.gif", "obstacle3.gif"};
        int randomIndex = (int) (Math.random() * obstacleImages.length);
        return new Image(obstacleImages[randomIndex]);
    }

    //Método para verificar colisiones personalizadas
    private boolean checkCustomCollision(ImageView car, ImageView obstacle, double margin) {
        Bounds carBounds = car.getBoundsInParent();

        double obsX = obstacle.getLayoutX() + margin;
        double obsY = obstacle.getLayoutY() + margin;
        double obsWidth = obstacle.getFitWidth() - 2 * margin;
        double obsHeight = obstacle.getFitHeight() - 2 * margin;

        if (carBounds.getMinX() < obsX + obsWidth &&
                carBounds.getMaxX() > obsX &&
                carBounds.getMinY() < obsY + obsHeight &&
                carBounds.getMaxY() > obsY) {
            return true;
        }
        return false;
    }

    //Aparición del power-up
    private void powerupAppear() {
        PauseTransition delay = new PauseTransition(Duration.seconds(30));
        delay.setOnFinished(event -> {
            if (!isPowerup) {
                KeyValue keyValue4 = new KeyValue(imageView4.layoutYProperty(), 400 + imageView4.getFitHeight());
                KeyFrame keyFrame4 = new KeyFrame(Duration.seconds(3), keyValue4);
                timeline4 = new Timeline(keyFrame4);
                timeline4.setCycleCount(1);
                timeline4.setOnFinished(e -> {
                    PauseTransition pause = new PauseTransition(Duration.seconds(5));
                    pause.setOnFinished(e2 -> {
                        imageView4.setLayoutY(-imageView4.getFitHeight());
                        timeline4.playFromStart();
                    });
                    pause.play();
                });
                timeline4.play();
            }
        });
        delay.play();
    }
}