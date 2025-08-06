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


public class AQ_T2_Ejercicio6 extends Application {

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {

        //Creo elementos Menu
        Menu menu1 = new Menu("_File");
        Menu menu2 = new Menu("_Edit");
        Menu menu3 = new Menu("_View");
        Menu menu4 = new Menu("_Navigate");
        Menu menu5 = new Menu("_Code");
        Menu menu6 = new Menu("_Refactor");
        Menu menu7 = new Menu("_Build");
        Menu menu8 = new Menu("_Run");
        Menu menu9 = new Menu("_Tools");
        Menu menu10 = new Menu("VC_S");
        Menu menu11 = new Menu("_Window");
        Menu menu12 = new Menu("_Help");
        //Creo MenuBar pasandole los elementos Menu
        MenuBar menuBar1 = new MenuBar(menu1, menu2, menu3, menu4, menu5,
                menu6, menu7, menu8, menu9, menu10, menu11, menu12);


        //Creo subelementos Menu
        Menu subMenu1 = new Menu("_New");
        FileInputStream foto1=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/open.png"));
        Image image1=new Image(foto1);
        ImageView view1=new ImageView(image1);
        view1.setFitHeight(15);
        view1.setFitWidth(15);
        MenuItem menuItem2 = new MenuItem("_Open",view1);
        Menu subMenu2 = new Menu("_Recent Projects");
        MenuItem menuItem4 = new MenuItem("Close Project");
        MenuItem menuItem5 = new MenuItem("Close All Projects");
        MenuItem menuItem6 = new MenuItem("Close Other Projects");
        //Declaro separador
        SeparatorMenuItem separador1 = new SeparatorMenuItem();

        FileInputStream foto2=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/settings.png"));
        Image image2=new Image(foto2);
        ImageView view2=new ImageView(image2);
        view2.setFitHeight(15);
        view2.setFitWidth(15);
        MenuItem menuItem7 = new MenuItem("Settings...",view2);
        menuItem7.setAccelerator(KeyCombination.keyCombination("CTRL+ALT+S"));
        FileInputStream foto3=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/projectStructure.png"));
        Image image3=new Image(foto3);
        ImageView view3=new ImageView(image3);
        view3.setFitHeight(15);
        view3.setFitWidth(15);
        MenuItem menuItem8 = new MenuItem("Project Structure...",view3);
        menuItem8.setAccelerator(KeyCombination.keyCombination("CTRL+ALT+SHIFT+S"));
        Menu subMenu3 = new Menu("File Properties");
        SeparatorMenuItem separador2 = new SeparatorMenuItem();
        Menu subMenu4 = new Menu("Local History");
        SeparatorMenuItem separador3 = new SeparatorMenuItem();

        FileInputStream foto4=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/save.png"));
        Image image4=new Image(foto4);
        ImageView view4=new ImageView(image4);
        view4.setFitHeight(15);
        view4.setFitWidth(15);
        MenuItem menuItem9 = new MenuItem("_Save All",view4);
        menuItem9.setAccelerator(KeyCombination.keyCombination("CTRL+S"));
        FileInputStream foto5=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/refresh.png"));
        Image image5=new Image(foto5);
        ImageView view5=new ImageView(image5);
        view5.setFitHeight(15);
        view5.setFitWidth(15);
        MenuItem menuItem10 = new MenuItem("Reload All from Disk",view5);
        menuItem10.setAccelerator(KeyCombination.keyCombination("CTRL+ALT+Y"));
        MenuItem menuItem11 = new MenuItem("Repair IDE");
        MenuItem menuItem12 = new MenuItem("Invalidate Caches...");
        SeparatorMenuItem separador4 = new SeparatorMenuItem();

        Menu subMenu5 = new Menu("Manage IDE Settings");
        Menu subMenu6 = new Menu("New Projects Setup");
        MenuItem menuItem13 = new MenuItem("Save File as Template...");
        SeparatorMenuItem separador5 = new SeparatorMenuItem();

        Menu subMenu7 = new Menu("Export");
        FileInputStream foto6=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/print.png"));
        Image image6=new Image(foto6);
        ImageView view6=new ImageView(image6);
        view6.setFitHeight(15);
        view6.setFitWidth(15);
        MenuItem menuItem14 = new MenuItem("_Print",view6);
        SeparatorMenuItem separador6 = new SeparatorMenuItem();
        MenuItem menuItem15 = new MenuItem("Power Safe Mode");
        SeparatorMenuItem separador7 = new SeparatorMenuItem();
        MenuItem menuItem16 = new MenuItem("E_xit");

        //Añado submenus al menu1
        menu1.getItems().addAll(subMenu1,menuItem2,subMenu2,menuItem4,menuItem5,menuItem6,separador1,
                menuItem7,menuItem8,subMenu3,separador2,
                subMenu4,separador3,
                menuItem9,menuItem10,menuItem11,menuItem12,separador4,
                subMenu5,subMenu6,menuItem13,separador5,
                subMenu7,menuItem14,separador6,menuItem15,separador7,menuItem16);

        //Creo subelementos subMenu
        MenuItem menuNew1 = new MenuItem("Project...");
        MenuItem menuNew2 = new MenuItem("Project from Existing Sources...");
        MenuItem menuNew3 = new MenuItem("Project from Version Control...");
        SeparatorMenuItem separador8 = new SeparatorMenuItem();
        MenuItem menuNew4 = new MenuItem("Module...");
        MenuItem menuNew5 = new MenuItem("Module from Existing Sources...");
        SeparatorMenuItem separador9 = new SeparatorMenuItem();

        FileInputStream foto7=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/class.png"));
        Image image7=new Image(foto7);
        ImageView view7=new ImageView(image7);
        view7.setFitHeight(15);
        view7.setFitWidth(15);
        MenuItem menuNew6 = new MenuItem("Java Class",view7);
        FileInputStream foto8=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/kotlin.png"));
        Image image8=new Image(foto8);
        ImageView view8=new ImageView(image8);
        view8.setFitHeight(15);
        view8.setFitWidth(15);
        MenuItem menuNew7 = new MenuItem("Kotlin Class/File",view8);
        FileInputStream foto9=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/text.png"));
        Image image9=new Image(foto9);
        ImageView view9=new ImageView(image9);
        view9.setFitHeight(15);
        view9.setFitWidth(15);
        MenuItem menuNew8 = new MenuItem("File",view9);
        FileInputStream foto10=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/scratches.png"));
        Image image10=new Image(foto10);
        ImageView view10=new ImageView(image10);
        view10.setFitHeight(15);
        view10.setFitWidth(15);
        MenuItem menuNew9 = new MenuItem("Scratch File",view10);
        menuNew9.setAccelerator(KeyCombination.keyCombination("CTRL+ALT+SHIFT+INSERT"));
        FileInputStream foto11=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/package.png"));
        Image image11=new Image(foto11);
        ImageView view11=new ImageView(image11);
        view11.setFitHeight(15);
        view11.setFitWidth(15);
        MenuItem menuNew10 = new MenuItem("Package",view11);
        FileInputStream foto12=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/xml.png"));
        Image image12=new Image(foto12);
        ImageView view12=new ImageView(image12);
        view12.setFitHeight(15);
        view12.setFitWidth(15);
        MenuItem menuNew11 = new MenuItem("FXML File",view12);
        FileInputStream foto13=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/class.png"));
        Image image13=new Image(foto13);
        ImageView view13=new ImageView(image13);
        view13.setFitHeight(15);
        view13.setFitWidth(15);
        MenuItem menuNew12 = new MenuItem("JavaFX Application",view13);
        FileInputStream foto14=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/java.png"));
        Image image14=new Image(foto14);
        ImageView view14=new ImageView(image14);
        view14.setFitHeight(15);
        view14.setFitWidth(15);
        MenuItem menuNew13 = new MenuItem("package-info.java",view14);
        FileInputStream foto15=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/java.png"));
        Image image15=new Image(foto15);
        ImageView view15=new ImageView(image15);
        view15.setFitHeight(15);
        view15.setFitWidth(15);
        MenuItem menuNew14 = new MenuItem("module-info.java",view15);
        menuNew14.setDisable(true);
        SeparatorMenuItem separador10 = new SeparatorMenuItem();

        FileInputStream foto16=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/html.png"));
        Image image16=new Image(foto16);
        ImageView view16=new ImageView(image16);
        view16.setFitHeight(15);
        view16.setFitWidth(15);
        MenuItem menuNew15 = new MenuItem("HTML File",view16);
        FileInputStream foto17=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/settings.png"));
        Image image17=new Image(foto17);
        ImageView view17=new ImageView(image17);
        view17.setFitHeight(15);
        view17.setFitWidth(15);
        MenuItem menuNew16 = new MenuItem("Resource Bundle",view17);
        FileInputStream foto18=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/settings.png"));
        Image image18=new Image(foto18);
        ImageView view18=new ImageView(image18);
        view18.setFitHeight(15);
        view18.setFitWidth(15);
        MenuItem menuNew17 = new MenuItem("EditorConfig File",view18);
        FileInputStream foto19=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/uiForm.png"));
        Image image19=new Image(foto19);
        ImageView view19=new ImageView(image19);
        view19.setFitHeight(15);
        view19.setFitWidth(15);
        Menu subMenu8 = new Menu("Swing UI Desinger",view19);

        //Añado subelementos al subMenu File
        subMenu1.getItems().addAll(menuNew1,menuNew2,menuNew3,separador8,
                menuNew4,menuNew5,separador9,
                menuNew6,menuNew7,menuNew8,menuNew9,menuNew10,menuNew11,menuNew12,menuNew13,menuNew14,separador10,
                menuNew15,menuNew16,menuNew17,subMenu8);

        FileInputStream foto20=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/uiForm.png"));
        Image image20=new Image(foto20);
        ImageView view20=new ImageView(image20);
        view20.setFitHeight(15);
        view20.setFitWidth(15);
        MenuItem menuNew18 = new MenuItem("GUI Form",view20);
        FileInputStream foto21=new FileInputStream(new File("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/uiForm.png"));
        Image image21=new Image(foto21);
        ImageView view21=new ImageView(image21);
        view21.setFitHeight(15);
        view21.setFitWidth(15);
        MenuItem menuNew19 = new MenuItem("Create Dialog Class",view21);

        //Añado subelementos al subMenu8
        subMenu8.getItems().addAll(menuNew18, menuNew19);

        //Creo BorderPane y le añado la MenuBar
        BorderPane borderPane1 = new BorderPane();
        borderPane1.setTop(menuBar1);

        //Muestro la escena
        Scene scene1 = new Scene(borderPane1, 800, 600);
        primaryStage.setScene(scene1);
        primaryStage.setTitle("T2 Ejercicio 6 - Félix Corral Tejero");
        primaryStage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
