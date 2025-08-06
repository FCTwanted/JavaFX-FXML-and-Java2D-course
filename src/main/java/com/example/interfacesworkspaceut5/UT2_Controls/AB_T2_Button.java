package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class AB_T2_Button extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws FileNotFoundException {

        //Creo botones
        Button boton1=new Button("BOTON1 ESTANDAR");
        Button boton2=new Button("BOTON2 ESTANDAR");
        Button boton3=new Button("BOTON3 ESTANDAR");
        //Asigno propiedades
        boton1.setBackground(Background.fill(Color.rgb(0,255,0)));
        boton2.setBackground(Background.fill(Color.rgb(0,255,255)));
        boton3.setBackground(Background.fill(Color.rgb(255,0,255)));

        //obtengo imagen
        FileInputStream foto1=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/save.png"));
        Image image1=new Image(foto1);
        ImageView view1=new ImageView(image1);
        view1.setFitHeight(200);
        view1.setFitWidth(200);
        //creo boton con imagen
        Button boton4=new Button("BOTON4 CON IMAGEN",view1);
        boton4.setBackground(Background.fill(Color.rgb(192,192,192)));

        //Declaro botones y fuente
        Button boton5=new Button("BOTON5 DESHABILITADO");
        Button boton6=new Button("Este es un boton muy largo pero no pasa nada porque es responsive. Este es un boton muy largo pero no pasa nada porque es responsive. Este es un boton muy largo pero no pasa nada porque es responsive");
        Font font4=new Font("Times New Roman",15);
        //asigno propiedades
        boton5.setFont(font4);
        boton5.setBackground(Background.fill(Color.BLACK));
        boton5.setDisable(true);
        boton6.setFont(font4);
        boton6.setWrapText(true);

        //Guardo todos los elementos en un vBox
        VBox vBox=new VBox();
        vBox.getChildren().addAll(boton1,boton2,boton3,boton4,boton5,boton6);

        //Muestro la escena
        Scene scene1=new Scene(vBox,500,500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 Propiedades de Botones - Félix Corral Tejero");
        stage1.show();

    }
}
