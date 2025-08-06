package com.example.interfacesworkspaceut5.UT4_FXML.AC_Calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class HelloApplication extends Application {


    FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/calculator.fxml"));

    @Override
    public void start(Stage stage) throws IOException {
        //Para que el fondo tenga transparecia
        Scene scene = new Scene(fxmlLoader.load(), Color.TRANSPARENT);
        //Para ocultar la interfaz
        stage.initStyle(StageStyle.TRANSPARENT);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}