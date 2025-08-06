package com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleButton;
import javafx.scene.shape.Circle;

public class HelloController2 {

    @FXML private Circle mercurio, venus, tierra, marte, jupiter, saturno, urano, neptuno;
    @FXML private Circle orbitaMercurio, orbitaVenus, orbitaTierra, orbitaMarte, orbitaJupiter, orbitaSaturno, orbitaUrano, orbitaNeptuno;
    @FXML private ToggleButton btnMercurio, btnVenus, btnTierra, btnMarte, btnJupiter, btnSaturno, btnUrano, btnNeptuno, btnAuto;
    @FXML private Slider slider;
    @FXML private Label txtMasa, txtRadio, txtRadioOrbital, txtPeriodoOrbital, txtPeriodoRotacion, txtSatelites;

    private double angleMercurio = 0, angleVenus = 0, angleTierra = 0, angleMarte = 0;
    private double angleJupiter = 0, angleSaturno = 0, angleUrano = 0, angleNeptuno = 0;
    private boolean autoRotate = false;

    private AnimationTimer timer;

    @FXML
    public void initialize() {
        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (!autoRotate) {
                actualizarPosiciones(newVal.doubleValue());
            }
        });

        btnAuto.setOnAction(event -> {
            autoRotate = btnAuto.isSelected();
            if (autoRotate) {
                iniciarAnimacion();
            } else {
                detenerAnimacion();
            }
        });

        configurarBotones();
    }

    private void iniciarAnimacion() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                angleMercurio += 4.15;
                angleVenus += 1.62;
                angleTierra += 1.0;
                angleMarte += 0.53;
                angleJupiter += 0.08;
                angleSaturno += 0.03;
                angleUrano += 0.011;
                angleNeptuno += 0.006;

                actualizarPosiciones(0);
            }
        };
        timer.start();
    }

    private void detenerAnimacion() {
        if (timer != null) {
            timer.stop();
        }
    }

    private void actualizarPosiciones(double sliderValue) {
        mercurio.setCenterX(orbitaMercurio.getLayoutX() + orbitaMercurio.getRadius() * Math.cos(Math.toRadians(angleMercurio + sliderValue)));
        mercurio.setCenterY(orbitaMercurio.getLayoutY() + orbitaMercurio.getRadius() * Math.sin(Math.toRadians(angleMercurio + sliderValue)));

        venus.setCenterX(orbitaVenus.getLayoutX() + orbitaVenus.getRadius() * Math.cos(Math.toRadians(angleVenus + sliderValue)));
        venus.setCenterY(orbitaVenus.getLayoutY() + orbitaVenus.getRadius() * Math.sin(Math.toRadians(angleVenus + sliderValue)));

        tierra.setCenterX(orbitaTierra.getLayoutX() + orbitaTierra.getRadius() * Math.cos(Math.toRadians(angleTierra + sliderValue)));
        tierra.setCenterY(orbitaTierra.getLayoutY() + orbitaTierra.getRadius() * Math.sin(Math.toRadians(angleTierra + sliderValue)));

        marte.setCenterX(orbitaMarte.getLayoutX() + orbitaMarte.getRadius() * Math.cos(Math.toRadians(angleMarte + sliderValue)));
        marte.setCenterY(orbitaMarte.getLayoutY() + orbitaMarte.getRadius() * Math.sin(Math.toRadians(angleMarte + sliderValue)));

        jupiter.setCenterX(orbitaJupiter.getLayoutX() + orbitaJupiter.getRadius() * Math.cos(Math.toRadians(angleJupiter + sliderValue)));
        jupiter.setCenterY(orbitaJupiter.getLayoutY() + orbitaJupiter.getRadius() * Math.sin(Math.toRadians(angleJupiter + sliderValue)));

        saturno.setCenterX(orbitaSaturno.getLayoutX() + orbitaSaturno.getRadius() * Math.cos(Math.toRadians(angleSaturno + sliderValue)));
        saturno.setCenterY(orbitaSaturno.getLayoutY() + orbitaSaturno.getRadius() * Math.sin(Math.toRadians(angleSaturno + sliderValue)));

        urano.setCenterX(orbitaUrano.getLayoutX() + orbitaUrano.getRadius() * Math.cos(Math.toRadians(angleUrano + sliderValue)));
        urano.setCenterY(orbitaUrano.getLayoutY() + orbitaUrano.getRadius() * Math.sin(Math.toRadians(angleUrano + sliderValue)));

        neptuno.setCenterX(orbitaNeptuno.getLayoutX() + orbitaNeptuno.getRadius() * Math.cos(Math.toRadians(angleNeptuno + sliderValue)));
        neptuno.setCenterY(orbitaNeptuno.getLayoutY() + orbitaNeptuno.getRadius() * Math.sin(Math.toRadians(angleNeptuno + sliderValue)));
    }

    private void configurarBotones() {
        btnMercurio.setOnAction(event -> mostrarDatos("Mercurio", "0.33 × 10^24 kg", "2,439.7 km", "57.9 × 10^6 km", "88 días", "59 días", "0"));
        btnVenus.setOnAction(event -> mostrarDatos("Venus", "4.87 × 10^24 kg", "6,051.8 km", "108.2 × 10^6 km", "225 días", "243 días", "0"));
        btnTierra.setOnAction(event -> mostrarDatos("Tierra", "5.97 × 10^24 kg", "6,371 km", "149.6 × 10^6 km", "365 días", "24 horas", "1"));
        btnMarte.setOnAction(event -> mostrarDatos("Marte", "0.64 × 10^24 kg", "3,389.5 km", "227.9 × 10^6 km", "687 días", "24.6 horas", "2"));
        btnJupiter.setOnAction(event -> mostrarDatos("Júpiter", "1,898 × 10^24 kg", "69,911 km", "778.5 × 10^6 km", "11.9 años", "9.9 horas", "79"));
        btnSaturno.setOnAction(event -> mostrarDatos("Saturno", "568 × 10^24 kg", "58,232 km", "1,429 × 10^6 km", "29.5 años", "10.7 horas", "83"));
        btnUrano.setOnAction(event -> mostrarDatos("Urano", "86.8 × 10^24 kg", "25,362 km", "2,870 × 10^6 km", "84 años", "17.2 horas", "27"));
        btnNeptuno.setOnAction(event -> mostrarDatos("Neptuno", "102 × 10^24 kg", "24,622 km", "4,498 × 10^6 km", "165 años", "16.1 horas", "14"));
    }

    private void mostrarDatos(String planeta, String masa, String radio, String radioOrbital, String periodoOrbital, String periodoRotacion, String satelites) {
        txtMasa.setText(masa);
        txtRadio.setText(radio);
        txtRadioOrbital.setText(radioOrbital);
        txtPeriodoOrbital.setText(periodoOrbital);
        txtPeriodoRotacion.setText(periodoRotacion);
        txtSatelites.setText(satelites);
    }
}
