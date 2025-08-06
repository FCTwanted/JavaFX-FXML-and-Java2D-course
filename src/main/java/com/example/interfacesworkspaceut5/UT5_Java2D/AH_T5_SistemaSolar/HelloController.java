package com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

public class HelloController {

    //Variables globales
    double posicionAnterior = 0; //Para restar posiciones en el slider.
    int identificadorPlaneta = 0; //Para identificar el planeta correspondiente al ToggleButton.
    Circle[] circleOrbitas, circlePlanetas; //Arrays de órbitas y planetas
    Timeline[] timeline = new Timeline[8]; //Array de Timelines
    boolean[] autoOff = new boolean[8]; //Array de indicador on/off del botón Auto.
    String[][] datos = {
            {"0'055 Tierras", "2440 km", "57 millones de km", "88 días", "59 días", "0"},
            {"0'866 Tierras", "6052 km", "108 millones de km", "225 días", "243 días", "0"},
            {"5'97e24 kg", "6371 km", "150 millones de km", "365 días", "24 horas", "1"},
            {"0'107 Tierras", "3390 km", "227 millones de km", "687 días", "24'6 horas", "2"},
            {"317 Tierras", "71492 km", "778 millones de km", "11 años", "10 horas", "≥ 95"},
            {"95'2 Tierras", "58232 km", "1426 millones de km", "29 años", "10 horas", "≥ 146"},
            {"14,5 Tierras", "25362 km", "2871 millones de km", "84 años", "17 horas", "≥ 27"},
            {"17'1 Tierras", "24622 km", "4498 millones de km", "164 años", "16 horas", "≥ 14"},
    };

    //Componentes FXML
    @FXML private Circle sol;
    @FXML private Circle mercurio, venus, tierra, marte, jupiter, saturno, urano, neptuno;
    @FXML private Circle orbitaMercurio, orbitaVenus, orbitaTierra, orbitaMarte, orbitaJupiter, orbitaSaturno, orbitaUrano, orbitaNeptuno;
    @FXML private ToggleButton btnMercurio, btnVenus, btnTierra, btnMarte, btnJupiter, btnSaturno, btnUrano, btnNeptuno, btnAuto;
    @FXML private Slider slider;
    @FXML private Label txtMasa, txtRadio, txtRadioOrbital, txtPeriodoOrbital, txtPeriodoRotacion, txtSatelites;

    //Método initialize
    @FXML
    public void initialize() {
        //Lleno arrays de órbitas y planetas
        circleOrbitas = new Circle[]{orbitaMercurio, orbitaVenus, orbitaTierra, orbitaMarte, orbitaJupiter, orbitaSaturno, orbitaUrano, orbitaNeptuno};
        circlePlanetas = new Circle[]{mercurio, venus, tierra, marte, jupiter, saturno, urano, neptuno};

        ToggleButton[] toggleButtons = {btnMercurio, btnVenus, btnTierra, btnMarte, btnJupiter, btnSaturno, btnUrano, btnNeptuno};

        for (int i = 0; i < toggleButtons.length; i++) {
            int index = i;  // Se usa una variable final para evitar problemas en las lambdas
            toggleButtons[i].setOnAction(event -> seleccionarPlaneta(index));
        }

        //Creo los 8 timelines
        for (int i = 0; i < 8; i++) {
            Rotate rotacion = new Rotate();
            rotacion.setPivotX(sol.getCenterX());
            rotacion.setPivotY(sol.getCenterY());
            circlePlanetas[i].getTransforms().add(rotacion);

            double factorEscala = 10000000; //Factor de escala para que la orbita vaya más rápido
            double periodoOrbital = getOrbitalPeriod(i) / factorEscala; // Obtener el periodo orbital en segundos
            if (periodoOrbital > 0) { // Asegurarse de que el periodo orbital sea válido
                KeyValue keyValue1 = new KeyValue(rotacion.angleProperty(), 360);
                KeyFrame keyFrame1 = new KeyFrame(Duration.seconds(periodoOrbital), keyValue1);

                timeline[i] = new Timeline();
                timeline[i].setCycleCount(Timeline.INDEFINITE);
                timeline[i].getKeyFrames().addAll(keyFrame1);
            } else {
                System.err.println("Error: El período orbital no es válido para el planeta " + i);
            }
        }


        //Configuro el slider
        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            double nuevaPosicion = newVal.doubleValue();
            double diferencia = nuevaPosicion - posicionAnterior;
            posicionAnterior = nuevaPosicion;

            Rotate rotacion = (Rotate) circlePlanetas[identificadorPlaneta].getTransforms().get(0);
            rotacion.setAngle(rotacion.getAngle() + diferencia);
        });

        //Configuro el botón "Auto"
        btnAuto.setOnAction(event -> {
            if (identificadorPlaneta >= 0) {
                if (btnAuto.isSelected()) {
                    if (timeline[identificadorPlaneta] != null) {
                        timeline[identificadorPlaneta].play();  //Reproducir animación
                        autoOff[identificadorPlaneta] = false; //Marcar como 'Auto'
                    }
                } else {
                    // Si no está seleccionado, pausa la animación
                    if (timeline[identificadorPlaneta] != null) {
                        timeline[identificadorPlaneta].pause();  //Pausar animación
                        autoOff[identificadorPlaneta] = true;    //Marcar como no 'Auto'
                    }
                }
            }
        });

    }

    //Método para obtener el período orbital en segundos
    private double getOrbitalPeriod(int index) {
        switch (index) {
            case 0: return 88L * 24 * 3600;   //Mercurio
            case 1: return 225L * 24 * 3600;  //Venus
            case 2: return 365L * 24 * 3600;  //Tierra
            case 3: return 687L * 24 * 3600;  //Marte
            case 4: return 4333L * 24 * 3600; //Júpiter
            case 5: return 10759L * 24 * 3600;//Saturno
            case 6: return 30687L * 24 * 3600;//Urano
            case 7: return 60190L * 24 * 3600;//Neptuno
            default: return 0;
        }
    }

    //Método para cargar los datos del planeta seleccionado
    private void cargarDatosPlaneta(int index) {
        txtMasa.setText(datos[index][0]);
        txtRadio.setText(datos[index][1]);
        txtRadioOrbital.setText(datos[index][2]);
        txtPeriodoOrbital.setText(datos[index][3]);
        txtPeriodoRotacion.setText(datos[index][4]);
        txtSatelites.setText(datos[index][5]);
    }

    //Método que selecciona el planeta y activa su órbita
    private void seleccionarPlaneta(int index) {
        identificadorPlaneta = index; //Asigno el planeta activo

        // Array con los ToggleButtons de los planetas
        ToggleButton[] toggleButtons = {btnMercurio, btnVenus, btnTierra, btnMarte, btnJupiter, btnSaturno, btnUrano, btnNeptuno};

        // Restablecer estilos de todos los botones y órbitas
        for (int i = 0; i < toggleButtons.length; i++) {
            circleOrbitas[i].setStroke(Color.WHITE); // Restablecer las órbitas
            toggleButtons[i].setStyle("-fx-background-color: \n" +
                    "        linear-gradient(#686868 0%, #232723 25%, #373837 75%, #757575 100%),\n" +
                    "        linear-gradient(#020b02, #3a3a3a),\n" +
                    "        linear-gradient(#9d9e9d 0%, #6b6a6b 20%, #343534 80%, #242424 100%),\n" +
                    "        linear-gradient(#8a8a8a 0%, #6b6a6b 20%, #343534 80%, #262626 100%),\n" +
                    "        linear-gradient(#777777 0%, #606060 50%, #505250 51%, #2a2b2a 100%);\n" +
                    "        -fx-text-fill: white;"); // Restablecer el estilo del botón
        }

        // Pintar la órbita y el borde del botón seleccionado de rojo
        circleOrbitas[identificadorPlaneta].setStroke(Color.RED);
        toggleButtons[identificadorPlaneta].setStyle("-fx-border-color: red; -fx-border-width: 2px; -fx-background-color: \n" +
                "        linear-gradient(#686868 0%, #232723 25%, #373837 75%, #757575 100%),\n" +
                "        linear-gradient(#020b02, #3a3a3a),\n" +
                "        linear-gradient(#9d9e9d 0%, #6b6a6b 20%, #343534 80%, #242424 100%),\n" +
                "        linear-gradient(#8a8a8a 0%, #6b6a6b 20%, #343534 80%, #262626 100%),\n" +
                "        linear-gradient(#777777 0%, #606060 50%, #505250 51%, #2a2b2a 100%);\n" +
                "        -fx-text-fill: white;");

        // Cargar los datos del planeta
        cargarDatosPlaneta(identificadorPlaneta);

        // Iniciar o pausar la animación según el estado del botón "Auto"
        if (btnAuto.isSelected()) {
            if (timeline[identificadorPlaneta] != null) {
                timeline[identificadorPlaneta].play();
            }
        } else {
            if (timeline[identificadorPlaneta] != null) {
                timeline[identificadorPlaneta].pause();
            }
        }
    }


}
