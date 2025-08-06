package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;


public class AP_T2_Ejercicio5 extends Application {

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {

        //Creo elementos Menu
        Menu menu1 = new Menu("_Menu1");
        Menu menu2 = new Menu("Menu2");
        Menu menu3 = new Menu("Menu3");
        //Creo MenuBar pasandole los elementos Menu
        MenuBar menuBar1 = new MenuBar(menu1, menu2, menu3);
        //Creo subelementos Menu
        Menu subMenu = new Menu("Menu11"); //Genero elemento Menu que sera submenu
        MenuItem menuItem2 = new MenuItem("Menu12");
        menuItem2.setDisable(true);
        MenuItem menuItem3 = new MenuItem("Menu13");
        MenuItem menuItem4 = new MenuItem("Menu14");
        //Declaro separador
        SeparatorMenuItem separador = new SeparatorMenuItem();

        //Añado submenus al menu1
        menu1.getItems().addAll(subMenu,menuItem2,menuItem3,separador,menuItem4);

        //Creo subelementos subMenu
        MenuItem menuItem5 = new MenuItem("menu111");
        MenuItem menuItem6 = new MenuItem("menu112");
        //Obtengo imagen
        FileInputStream foto1=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/save.png"));
        Image image1=new Image(foto1);
        ImageView view1=new ImageView(image1);
        view1.setFitHeight(15);
        view1.setFitWidth(15);
        MenuItem menuItem7 = new MenuItem("Save",view1);
        //Especifico el atajo de teclado
        menuItem7.setAccelerator(KeyCombination.keyCombination("SHORTCUT+S"));
        //Añado subelementos al subMenu
        subMenu.getItems().addAll(menuItem5, menuItem6, menuItem7);

        //Creo BorderPane y le añado la MenuBar
        BorderPane borderPane1 = new BorderPane();
        borderPane1.setTop(menuBar1);

        //Muestro la escena
        Scene scene1 = new Scene(borderPane1, 400, 300);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Ejercicio 5 - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
