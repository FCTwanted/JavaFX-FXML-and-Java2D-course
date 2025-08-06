package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;


public class AO_T2_MenuBar extends Application {

    @Override
    public void start(Stage primaryStage) {

        //Creo elementos Menu
        Menu menu1 = new Menu("Menu1");
        Menu menu2 = new Menu("Menu2");
        Menu menu3 = new Menu("Menu3");
        //Creo MenuBar pasandole los elementos Menu
        MenuBar menuBar1 = new MenuBar(menu1, menu2, menu3);
        //Tambien se pueden añadir asi
        //menuBar1.getMenus().addAll(menu1, menu2, menu3);

        //Creo subelementos Menu
        MenuItem menuItem1 = new MenuItem("Menu1.1");
        MenuItem menuItem2 = new MenuItem("Menu1.2");
        MenuItem menuItem3 = new MenuItem("Menu1.3");
        //Añado submenus al menu1
        menu1.getItems().addAll(menuItem1,menuItem2,menuItem3);

        //Creo subelementos Menu
        MenuItem menuItem4 = new MenuItem("Menu2.1");
        Menu subMenu = new Menu("SubMenu"); //Genero elemento Menu que sera submenu
        //Creo subelementos subMenu
        MenuItem menuItem5 = new MenuItem("subMenu1.1");
        MenuItem menuItem6 = new MenuItem("subMenu1.2");
        MenuItem menuItem7 = new MenuItem("subMenu1.3");
        //Añado subelementos al subMenu
        subMenu.getItems().addAll(menuItem5, menuItem6, menuItem7);
        //Añado submenus al menu2
        menu2.getItems().addAll(menuItem4,subMenu);

        //Creo BorderPane y le añado la MenuBar
        BorderPane borderPane1 = new BorderPane();
        borderPane1.setTop(menuBar1);

        //Muestro la escena
        Scene scene1 = new Scene(borderPane1, 750, 400);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Menu - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
