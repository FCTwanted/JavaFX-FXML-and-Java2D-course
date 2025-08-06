package com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador;

import com.example.interfacesworkspaceut5.UT4_FXML.AD_Escenas.HelloApplication;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class HelloController {

    @FXML
    private Button btnCancel;

    @FXML
    private Button btnOK;

    @FXML
    private Button btnOK1;

    @FXML
    private Button btnExaminar;

    @FXML
    private Button btnAtras;

    @FXML
    private ComboBox<String> comboBoxLang;

    @FXML
    private ImageView imgIcon;

    @FXML
    private Label labelSelectLang;

    @FXML
    private CheckBox ch1;

    @FXML
    private CheckBox ch2;

    @FXML
    private ComboBox<String> comboBoxComponentes;

    @FXML
    private TextField txtFieldDirectory;

    @FXML
    private Label labelSpace;

    @FXML
    private Label labelRes1;

    @FXML
    private Label labelRes2;

    @FXML
    private Label labelRes3;

    @FXML
    private Label labelRes4;

    @FXML
    private Label labelRes5;

    @FXML
    private Label labelRes6;

    static Configuration configuration = new Configuration();

     public void initialize() {
         if (comboBoxLang != null) {
             comboBoxLang.getItems().addAll("English", "Español", "Français", "Deutsch");
             comboBoxLang.getSelectionModel().select("Español");
         }
         if (comboBoxComponentes != null) {
             comboBoxComponentes.getItems().addAll("General", "Personalizada");
             comboBoxComponentes.getSelectionModel().select("General");
             ch1.setSelected(true);
             ch2.setSelected(true);

             // Agregar el manejador de cambios de selección aquí
             comboBoxComponentes.setOnAction(event -> {
                 String selectedOption = comboBoxComponentes.getValue();
                 if (selectedOption.equals("Personalizada")) {
                     ch1.setSelected(false);
                     ch2.setSelected(false);
                     labelSpace.setText("Espacio requerido: 30.0MB");
                 } else {
                     ch1.setSelected(true);
                     ch2.setSelected(true);
                     labelSpace.setText("Espacio requerido: 60.8MB");
                 }
             });

             ch1.setOnAction(event -> {
                 if((ch1.isSelected())&&(ch2.isSelected())) {
                     comboBoxComponentes.setValue("General");
                     labelSpace.setText("Espacio requerido: 60.8MB");
                 } else {
                     if(ch1.isSelected()) {
                         labelSpace.setText("Espacio requerido: 59.8MB");
                     } else {
                             labelSpace.setText("Espacio requerido: 30.0MB");
                     }
                     comboBoxComponentes.setValue("Personalizada");
                 }
             });

             ch2.setOnAction(event -> {
                 if((ch1.isSelected())&&(ch2.isSelected())) {
                     comboBoxComponentes.setValue("General");
                     labelSpace.setText("Espacio requerido: 60.8MB");
                 } else {
                     if(ch2.isSelected()) {
                         labelSpace.setText("Espacio requerido: 31.0MB");
                     } else {
                         labelSpace.setText("Espacio requerido: 30.0MB");
                     }
                     comboBoxComponentes.setValue("Personalizada");
                 }
             });
         }
     }

    @FXML
     void cancelar(ActionEvent event) { Platform.exit(); }

    @FXML
    void examinar(ActionEvent event) {
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Selecciona un directorio");
        Stage stage = (Stage) btnExaminar.getScene().getWindow();
        txtFieldDirectory.setText(directoryChooser.showDialog(stage).getAbsolutePath());
    }

    @FXML
    void siguiente(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador2.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador.HelloController controller = fxmlLoader.getController();
        configuration.setLang(comboBoxLang.getValue());

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void siguiente2(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador3.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador.HelloController controller = fxmlLoader.getController();

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void siguiente3(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador4.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador.HelloController controller = fxmlLoader.getController();
        configuration.setAceptaTerminos(true);

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void siguiente4(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador5.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador.HelloController controller = fxmlLoader.getController();
        configuration.setTipoInstalacion(comboBoxComponentes.getValue());
        configuration.setComponents(List.of(ch1.isSelected(), ch2.isSelected()));

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void siguiente5(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador6.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador.HelloController controller = fxmlLoader.getController();
        configuration.setDirectory(txtFieldDirectory.getText());
        controller.labelRes1.setText(configuration.getLang());
        controller.labelRes2.setText(configuration.getAceptaTerminos().toString());
        controller.labelRes3.setText(configuration.getTipoInstalacion());
        controller.labelRes4.setText(configuration.getComponents().get(0).toString());
        controller.labelRes5.setText(configuration.getComponents().get(1).toString());
        if (!txtFieldDirectory.getText().isEmpty()) {
            controller.labelRes6.setText(configuration.getDirectory());
        }

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void atras(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador2.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void atras2(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador3.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        Stage stage = (Stage) btnOK.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void atras3(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador5.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        Stage stage = (Stage) btnAtras.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }

    @FXML
    void atras4(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/interfacesworkspaceut5/instalador4.fxml"));
        Scene scene2 = new Scene(fxmlLoader.load());

        Stage stage = (Stage) btnOK1.getScene().getWindow(); //devuelve el stage (window)
        stage.setScene(scene2); //necesito pasarle la escena al stage.
    }
}
