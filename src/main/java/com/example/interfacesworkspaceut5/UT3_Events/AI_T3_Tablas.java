package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class AI_T3_Tablas extends Application {

    public static void main(String[] args) {launch(args);}

    public static class Persona {
        private String nombre;
        private String apellidos;
        private LocalDate fecha;

        public Persona(String nombre, String apellidos, LocalDate fecha) {
            this.nombre = nombre;
            this.apellidos = apellidos;
            this.fecha = fecha;
        }
        public String getNombree() {
            return nombre;
        }
        public String getApellidoo() {
            return apellidos;
        }
        public LocalDate getFechaa() {
            return fecha;
        }
    }

    @Override
    public void start(Stage stage1) throws Exception {

        //Creo Table y Columns
        TableView tableView1 = new TableView<>();
        TableColumn tableColumn1 = new TableColumn<>("Nombre");
        TableColumn tableColumn2 = new TableColumn<>("Apellidos");
        TableColumn tableColumn3 = new TableColumn<>("Fecha nacimiento");
        tableView1.getColumns().addAll(tableColumn1, tableColumn2, tableColumn3);
        tableView1.setTableMenuButtonVisible(true);

        //Manejo de filas
        tableColumn1.setCellValueFactory(new PropertyValueFactory("nombree")); //ha de coincidir con el getter
        tableColumn2.setCellValueFactory(new PropertyValueFactory("Apellidoo")); //ha de coincidir con el getter
        tableColumn3.setCellValueFactory(new PropertyValueFactory("Fechaa")); //ha de coincidir con el getter

        Persona persona1 = new Persona("Maribel", "Verdú", LocalDate.parse("1970-10-06"));
        Persona persona2 = new Persona("Liberto", "Baltasar", LocalDate.parse("1998-06-06"));
        Persona persona3 = new Persona("Alejandro", "Garrido", LocalDate.parse("1970-02-15"));
        Persona persona4 = new Persona("Diego", "Goujón", LocalDate.parse("1995-07-08"));
        tableView1.getItems().addAll(persona1, persona2, persona3, persona4);


        //Añado el elemento Table en un StackPane
        StackPane root = new StackPane();
        root.setPadding(new Insets(10));
        root.getChildren().add(tableView1);

        //Construyo la escena
        Scene scene1=new Scene(root,500,500);
        stage1.setTitle("T3 Button D - Félix Corral Tejero");
        stage1.setScene(scene1);
        stage1.show();
    }
}
