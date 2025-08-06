package com.example.interfacesworkspaceut5.UT2_Controls;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class AA_T2_Label extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage1) throws FileNotFoundException {
        //Creacion de etiquetas
        Label label1 = new Label("ESTA ES LA ETIQUETA 1");
        Label label2 = new Label("ESTA ES LA ETIQUETA 2, DE COLOR ROJO");
        Label label3 = new Label("ESTA ES LA ETIQUETA 3, CON FONDO AZUL");
        Label label4 = new Label("ESTA ES LA ETIQUETA 4, DE FUENTE Times New Roman, SIZE 15");
        Label label5 = new Label("ESTA ES LA ETIQUETA 5, CON FONDO Y TAMAÑO MÍNIMO");

        //Creo una tipo de fuente
        Font font4=new Font("Times New Roman",15);

        //Especifico propiedades de color, tipo de fuente y tamaño de las etiquetas
        label2.setTextFill(Color.RED);
        label3.setBackground(Background.fill(Color.BLUE));
        label4.setFont(font4);
        label5.setBackground(Background.fill(Color.GREEN));
        label5.setMinSize(500,30);

        //Obtengo imagen
        FileInputStream foto1=new FileInputStream("src/main/java/com/example/interfacesworkspaceut5/UT2_Controls/AQ_T2_img/save.png");
        Image image1=new Image(foto1);
        ImageView imageView1=new ImageView(image1);
        //Nueva etiqueta con la foto:
        Label label6=new Label("ESTA ES LA ETIQUETA 6, CON FOTO",imageView1);

        //Guardo todos los elementos en un vBox
        VBox vBox1=new VBox();
        vBox1.getChildren().addAll(label1,label2,label3,label4,label5,label6);

        //Construyo la escena
        Scene scene1=new Scene(vBox1,500,500);
        stage1.setScene(scene1);
        stage1.setTitle("T2 Labels - Félix Corral Tejero");
        stage1.show();

    }
}
