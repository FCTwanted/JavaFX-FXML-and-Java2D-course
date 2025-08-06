package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class AF_T1_AnchorPane extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws Exception {

        Button button1 = new Button("Botón 1");
        Button button2 = new Button("Botón 2");
        Button button3 = new Button("Botón 3");
        Button button4 = new Button("Botón 4");
        Button button5 = new Button("Botón 5");

        AnchorPane anchorPane1 = new AnchorPane();

        AnchorPane.setTopAnchor(button2, 50.0);
        AnchorPane.setLeftAnchor(button2, 50.0);

        AnchorPane.setTopAnchor(button1, 10.0);
        AnchorPane.setLeftAnchor(button1, 10.0);
        AnchorPane.setRightAnchor(button1, 10.0);

        AnchorPane.setTopAnchor(button4, 60.0);
        AnchorPane.setLeftAnchor(button4, 60.0);
        AnchorPane.setRightAnchor(button4, 60.0);
        AnchorPane.setBottomAnchor(button4, 60.0);

        AnchorPane.setLeftAnchor(button3, 80.0);
        AnchorPane.setRightAnchor(button3, 80.0);
        AnchorPane.setBottomAnchor(button3, 90.0);

        //Si no tenemos un .add para añadir los botones, necesitamos un método getChildren:
        anchorPane1.getChildren().addAll(button1, button4, button5, button2, button3);

        Scene scene1 = new Scene(anchorPane1, 500, 500);

        stage1.setScene(scene1);
        stage1.setTitle("T1 4. AnchorPane - Félix Corral Tejero");
        stage1.show();

    }
}
