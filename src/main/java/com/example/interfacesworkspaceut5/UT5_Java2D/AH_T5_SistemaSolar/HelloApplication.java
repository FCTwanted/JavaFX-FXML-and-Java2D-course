package com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/sistemaSolar.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 700, 435);
        stage.setTitle("UT5 - SistemaSolar - Félix Corral");
        stage.setScene(scene);
        stage.show();       
    }

    public static void main(String[] args) {
        launch();
    }
}