package com.example.interfacesworkspaceut5.UT2_Controls;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AN_T2_Ejercicio4 extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        //ComboBox con numeros del 8 al 32
        ComboBox<String> comboBox1 = new ComboBox<>();
        comboBox1.setPromptText("Num");
        for (int i = 8; i <= 32; i++) {
            comboBox1.getItems().add(String.valueOf(i));
        }

        //ComboBox con colores aleatorios
        ComboBox<Label> comboBox2 = new ComboBox<>();
        comboBox2.setPromptText("Colores");
        Random random = new Random(); //Para generar aleatorios
        for (int i = 0; i < 80; i++) {
            //Genero valores RGB aleatorios del 0 al 255
            int red = random.nextInt(256);
            int green = random.nextInt(256);
            int blue = random.nextInt(256);
            //Genero etiqueta vacía con un tamaño determinado
            Label label = new Label();
            label.setMinSize(80.0, 20.0);
            //Asigno los valores RGB al background de la etiqueta
            label.setBackground(Background.fill(Color.rgb(red, green, blue)));
            comboBox2.getItems().add(label);
        }

        //ComboBox con gradiente oscuro
        ComboBox<Label> comboBox3 = new ComboBox<>();
        comboBox3.setPromptText("Gradiente oscuro");
        for (int i = 0; i < 20; i++) {
            //Multiplico el valor de i por numeros constantes
            int red = i*8;
            int green = i*12;
            int blue = i*2;
            //Genero etiqueta vacía con un tamaño determinado
            Label label = new Label();
            label.setMinSize(80.0, 20.0);
            //Asigno los valores RGB al background de la etiqueta
            label.setBackground(Background.fill(Color.rgb(red, green, blue)));
            comboBox3.getItems().add(label);
        }

        //ComboBox con gradiente claro
        ComboBox<Label> comboBox4 = new ComboBox<>();
        comboBox4.setPromptText("Gradiente claro");
        for (int i = 0; i < 20; i++) {
            //Multiplico el valor de i por numeros constantes
            int red = i*8;
            int green = i*12;
            int blue = i*2;
            //Genero etiqueta vacía con un tamaño determinado
            Label label = new Label();
            label.setMinSize(80.0, 20.0);
            //Restando los valores RGB al valor maximo 255, obtenemos los colores complementarios
            label.setBackground(Background.fill(Color.rgb((255-red), (255-green), (255-blue))));
            comboBox4.getItems().add(label);
        }

        //ComboBox con fuentes
        ComboBox<Label> comboBox5 = new ComboBox<>();
        comboBox5.setPromptText("Fuentes");
        //Declaro las fuentes
        Font fuente1 = new Font("Times New Roman", 12);
        Font fuente2 = new Font("Tahoma", 16);
        Font fuente3 = new Font("Arial Black", 16);
        Font fuente4 = new Font("Verdana", 16);
        Font fuente5 = new Font("Arial", 16);
        Font fuente6 = new Font("Impact", 16);
        Font fuente7 = new Font("Calibri", 16);
        //Las meto en una lista de fuentes
        List<Font> listaFuentes = new ArrayList<>();
        listaFuentes.add(fuente1);
        listaFuentes.add(fuente2);
        listaFuentes.add(fuente3);
        listaFuentes.add(fuente4);
        listaFuentes.add(fuente5);
        listaFuentes.add(fuente6);
        listaFuentes.add(fuente7);
        //Recorro la lista y voy asignando las fuentes a Labels
        for (Font fuente : listaFuentes) {
            //fuente.getName() para que la etiqueta muestre el nombre de la fuente
            Label label = new Label(fuente.getName());
            label.setFont(fuente);
            comboBox5.getItems().add(label);
        }

        //Creo Hbox y le añado los ComboBox
        HBox hB1 = new HBox();
        hB1.getChildren().addAll(comboBox1, comboBox2, comboBox3, comboBox4, comboBox5);

        //Muestro la escena
        Scene scene1 = new Scene(hB1, 750, 400);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Ejercicio 4 - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}