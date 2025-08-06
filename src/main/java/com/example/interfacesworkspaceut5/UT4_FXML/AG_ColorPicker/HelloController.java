package com.example.interfacesworkspaceut5.UT4_FXML.AG_ColorPicker;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Random;
import java.util.Scanner;

public class HelloController {

    @FXML
    private Slider redbar, greenbar, bluebar, opacitybar;
    @FXML
    private TextField txtred, txtgreen, txtblue, txtopacity;
    @FXML
    private Label colorDisplay;
    @FXML
    private MenuItem resetMenuItem, randomMenuItem, cyanMenuItem, magentaMenuItem, yellowMenuItem;
    @FXML
    private MenuItem blackMenuItem, whiteMenuItem, orangeMenuItem, brownMenuItem, pinkMenuItem, exitMenuItem;

    @FXML
    public void initialize() {
        // Configuración inicial
        redbar.setValue(50);
        greenbar.setValue(205);
        bluebar.setValue(50);
        opacitybar.setValue(1);

        // Actualizar TextFields
        txtred.setText(String.valueOf((int) redbar.getValue()));
        txtgreen.setText(String.valueOf((int) greenbar.getValue()));
        txtblue.setText(String.valueOf((int) bluebar.getValue()));
        txtopacity.setText(String.format("%.2f", opacitybar.getValue()));

        // Listeners para sliders
        redbar.valueProperty().addListener((observable, oldValue, newValue) -> updateColor());
        greenbar.valueProperty().addListener((observable, oldValue, newValue) -> updateColor());
        bluebar.valueProperty().addListener((observable, oldValue, newValue) -> updateColor());
        opacitybar.valueProperty().addListener((observable, oldValue, newValue) -> updateColor());

        // Listeners para los elementos del menú
        resetMenuItem.setOnAction(event -> resetColor());
        randomMenuItem.setOnAction(event -> randomColor());
        exitMenuItem.setOnAction(event -> exit());
        cyanMenuItem.setOnAction(event -> setColor(0, 255, 255, 1));
        magentaMenuItem.setOnAction(event -> setColor(255, 0, 255, 1));
        yellowMenuItem.setOnAction(event -> setColor(255, 255, 0, 1));
        blackMenuItem.setOnAction(event -> setColor(0, 0, 0, 1));
        whiteMenuItem.setOnAction(event -> setColor(255, 255, 255, 1));
        orangeMenuItem.setOnAction(event -> setColor(255, 165, 0, 1));
        brownMenuItem.setOnAction(event -> setColor(150, 75, 0, 1));
        pinkMenuItem.setOnAction(event -> setColor(255, 192, 203, 1));

        // Inicializar el color
        updateColor();
    }

    private void resetColor() {
        setColor(255, 255, 255, 1); // Blanco
    }

    private void randomColor() {
        Random random = new Random();
        setColor(random.nextInt(256), random.nextInt(256), random.nextInt(256), random.nextDouble());
    }

    private void setColor(int red, int green, int blue, double opacity) {
        redbar.setValue(red);
        greenbar.setValue(green);
        bluebar.setValue(blue);
        opacitybar.setValue(opacity);
        updateColor();
    }

    private void updateColor() {
        int red = (int) redbar.getValue();
        int green = (int) greenbar.getValue();
        int blue = (int) bluebar.getValue();
        double opacity = opacitybar.getValue();

        txtred.setText(String.valueOf(red));
        txtgreen.setText(String.valueOf(green));
        txtblue.setText(String.valueOf(blue));
        txtopacity.setText(String.format("%.2f", opacity));

        colorDisplay.setStyle("-fx-background-color: rgba(" + red + ", " + green + ", " + blue + ", " + opacity + ");");
    }

    @FXML
    void load(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Abrir archivo de color");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("DAM2", "*.txt"));
        fileChooser.setInitialDirectory(new File("src/main/saved"));

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try (Scanner scanner = new Scanner(file)) {
                if (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] values = line.split(" ");

                    if (values.length == 4) {
                        int red = Math.max(0, Math.min(255, Integer.parseInt(values[0])));
                        int green = Math.max(0, Math.min(255, Integer.parseInt(values[1])));
                        int blue = Math.max(0, Math.min(255, Integer.parseInt(values[2])));
                        double opacity = Math.max(0.00, Math.min(1.00, Double.parseDouble(values[3])));

                        redbar.setValue(red);
                        greenbar.setValue(green);
                        bluebar.setValue(blue);
                        opacitybar.setValue(opacity);

                        updateColor();
                    } else {
                        System.err.println("El archivo no tiene el formato correcto.");
                    }
                }
            } catch (FileNotFoundException e) {
                System.err.println("Archivo no encontrado: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.err.println("Error al convertir los valores del archivo: " + e.getMessage());
            }
        }
    }

    @FXML
    void savePrefered(ActionEvent event) {

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar color preferido en un archivo .txt");
        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("DAM2", "*.txt"));
        fileChooser.setInitialDirectory(new File("src/main/saved"));

        File file = fileChooser.showSaveDialog(null);
        String opacity = txtopacity.getText().replace(',', '.');
        if (file != null) {
            try {
                PrintWriter printWriter = new PrintWriter(file);
                printWriter.println(txtred.getText() + " " + txtgreen.getText() + " " + txtblue.getText() + " " + opacity);
                printWriter.close();
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    void about(ActionEvent event) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About");
        alert.setHeaderText(null);  // No se necesita encabezado
        alert.setContentText("DAM2 ©2024");

        ButtonType okButton = new ButtonType("OK");

        alert.getButtonTypes().setAll(okButton);

        alert.showAndWait();
    }


    @FXML
    void exit() {
        Platform.exit();
    }
}
