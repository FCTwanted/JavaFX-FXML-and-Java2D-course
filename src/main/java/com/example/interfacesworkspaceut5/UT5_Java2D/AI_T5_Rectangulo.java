package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AI_T5_Rectangulo extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 270);

        Rectangle rect1 = new Rectangle(50,20,120,60); //x, y, width, height
        pane1.getChildren().addAll(rect1, new Text(20, 54, "R1"));

        Rectangle rect2 = new Rectangle(50,100,120,60);
        rect2.setFill(null);
        rect2.setStroke(Color.BLUE);
        pane1.getChildren().addAll(rect2, new Text(20, 134, "R2"));


        Rectangle rect3 = new Rectangle(50,180,120,60);
        rect3.setArcHeight(30);
        rect3.setArcWidth(30);
        rect3.setFill(Color.LIMEGREEN);
        pane1.getChildren().addAll(rect3, new Text(20, 214, "R3"));


        Rectangle rect4 = new Rectangle(220,100,250,60);
        rect4.setFill(Color.color(Math.random(), Math.random(), Math.random()));
        rect4.setStroke(Color.BLACK);
        Rectangle rect5 = new Rectangle(220,100,250,60);
        rect5.setFill(Color.color(Math.random(), Math.random(), Math.random()));
        rect5.setStroke(Color.BLACK);
        rect5.setRotate(45);
        Rectangle rect6 = new Rectangle(220,100,250,60);
        rect6.setFill(Color.color(Math.random(), Math.random(), Math.random()));
        rect6.setStroke(Color.BLACK);
        rect6.setRotate(90);
        Rectangle rect7 = new Rectangle(220,100,250,60);
        rect7.setFill(Color.color(Math.random(), Math.random(), Math.random()));
        rect7.setStroke(Color.BLACK);
        rect7.setRotate(135);
        pane1.getChildren().addAll(rect4, rect5, rect6, rect7);


        //Construyo la escena
        stage.setTitle("T5 Rectangulos - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
