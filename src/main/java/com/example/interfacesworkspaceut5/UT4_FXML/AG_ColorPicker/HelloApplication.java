package com.example.interfacesworkspaceut5.UT4_FXML.AG_ColorPicker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/colorPicker.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("UT4 - ColorPicker - Félix Corral");
        stage.setScene(scene);
        stage.show();       
    }

    public static void main(String[] args) {
        launch();
    }
}