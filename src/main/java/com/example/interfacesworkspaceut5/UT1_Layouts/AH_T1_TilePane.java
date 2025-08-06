package com.example.interfacesworkspaceut5.UT1_Layouts;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;

public class AH_T1_TilePane extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) {
        TilePane tilePane1= new TilePane();

        //Configuramos las dimensiones de los botones
        tilePane1.setPrefColumns(5); //Definimos cuántas columnas tendrá el TlePane
        tilePane1.setHgap(5); //Espacio horizontal entre botones
        tilePane1.setVgap(25); //Espacio vertical entre botones

        for (int i=1; i<=20; i++){
            Button button= new Button("BOTÓN " + i);
            tilePane1.getChildren().add(button);
            button.setId("B" + i);
        }//Fin for

        //Modificamos el botón 7
        Button button7= (Button) tilePane1.lookup("#B7");
        button7.setText("PRUEBA DE MODIFICACIÓN B7");

        Scene scene1= new Scene(tilePane1);

        stage1.setScene(scene1);
        stage1.setTitle("T1 4. TilePane - Félix Corral Tejero");
        stage1.show();
    }
}
