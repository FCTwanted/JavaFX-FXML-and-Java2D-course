package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class AE_T1_BorderPane extends Application {

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) throws Exception {

        Label head = new Label("Top");
        head.setStyle("-fx-alignment: center; -fx-background-color: cyan");
        head.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        head.setMinHeight(50);

        Label left = new Label("Left");
        left.setStyle("-fx-alignment: center; -fx-background-color: lime");
        left.setMinWidth(50);
        left.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);

        Label center = new Label("Center");
        center.setStyle("-fx-alignment: center; -fx-background-color: white");
        center.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        center.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);

        Label right = new Label("Right");
        right.setStyle("-fx-alignment: center; -fx-background-color: yellow");
        right.setMinWidth(50);
        right.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);

        Label bottom = new Label("Bottom");
        bottom.setStyle("-fx-alignment: center; -fx-background-color: orange");
        bottom.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        bottom.setMinHeight(50);

        BorderPane.setAlignment(head, Pos.CENTER);
        BorderPane.setAlignment(left, Pos.CENTER);
        BorderPane.setAlignment(center, Pos. CENTER);
        BorderPane.setAlignment(right, Pos.CENTER);
        BorderPane.setAlignment(bottom, Pos.CENTER);
        BorderPane borderPane1 = new BorderPane();

        borderPane1.setTop(head);
        borderPane1.setLeft(left);
        borderPane1.setCenter(center);
        borderPane1.setRight(right);
        borderPane1.setBottom(bottom);
        borderPane1.setPrefSize(500, 500);

        Scene scene1 = new Scene(borderPane1, 500, 500);
        primaryStage.setScene(scene1);

        primaryStage.show();
    }


}
