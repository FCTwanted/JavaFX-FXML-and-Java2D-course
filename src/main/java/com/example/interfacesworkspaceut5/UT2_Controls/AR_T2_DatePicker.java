package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AR_T2_DatePicker extends Application {

    @Override
    public void start(Stage stage1) throws Exception {
        DatePicker datePicker1 = new DatePicker();
        Text text1 = new Text("Seleccione una fecha");

        HBox hBox1 = new HBox();
        hBox1.getChildren().addAll(text1, datePicker1);

        Scene scene1 = new Scene(hBox1, 500, 500);

        stage1.setScene(scene1);
        stage1.setTitle("T2 11 DatePicker - Félix Corral Tejero");
        stage1.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
