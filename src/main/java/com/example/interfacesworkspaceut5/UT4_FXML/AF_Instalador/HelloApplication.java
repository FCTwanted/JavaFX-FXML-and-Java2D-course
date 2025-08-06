package com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador1.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 400, 180);

        Image icon = new Image(HelloApplication.class.getResourceAsStream("/imgs/icono.png"));
        stage.getIcons().add(icon);

        stage.setTitle("UT4 - Instalación de Bandicam - Félix Corral");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}