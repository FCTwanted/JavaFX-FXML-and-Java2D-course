package com.example.interfacesworkspaceut5.UT5_Java2D;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AJ_T5_Drag extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Pane pane1 = new Pane();
        Scene scene1 = new Scene(pane1, 500, 500);

        Rectangle rect1 = new Rectangle(50,50,200,100); //x, y, width, height
        rect1.setFill(Color.YELLOW);
        pane1.getChildren().addAll(rect1);

        rect1.setOnMousePressed(e1 -> {
            rect1.setOnMouseDragged(e2->{
                rect1.setTranslateX(e2.getSceneX()-e1.getSceneX());
                rect1.setTranslateY(e2.getSceneY()-e1.getSceneY());
            });
        });
        rect1.setOnMouseReleased( e3 -> {
            rect1.setLayoutX(rect1.getLayoutX()+rect1.getTranslateX());
            rect1.setLayoutY(rect1.getLayoutY()+rect1.getTranslateY());

            rect1.setTranslateX(0);
            rect1.setTranslateY(0);
        });

        //Construyo la escena
        stage.setTitle("T5 Linea - Félix Corral Tejero");
        stage.setScene(scene1);
        stage.show();
    }
}
