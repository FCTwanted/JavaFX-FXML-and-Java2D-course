package com.example.interfacesworkspaceut5.UT5_Java2D.AH_T5_SistemaSolar;

import javafx.animation.Timeline;
import javafx.scene.shape.Circle;

public class Planeta {
    private String name;
    private String masa;
    private String radio;
    private String periodoOrbital;
    private String periodoRotacion;
    private String radioOrbital;
    private int numSatelites;
    private Circle planeta;
    private Circle orbita;
    private Timeline timeline;
    private boolean activo;

    public Planeta(String name, String masa, String radio, String periodoOrbital, String periodoRotacion, String radioOrbital, int numSatelites, Circle planeta, Circle orbita) {
        this.name = name;
        this.masa = masa;
        this.radio = radio;
        this.periodoOrbital = periodoOrbital;
        this.periodoRotacion = periodoRotacion;
        this.radioOrbital = radioOrbital;
        this.numSatelites = numSatelites;
        this.planeta = planeta;
        this.orbita = orbita;
        this.activo = false;
    }

    public String getName() {
        return name;
    }

    public String getMasa() {
        return masa;
    }

    public String getRadio() {
        return radio;
    }

    public String getPeriodo() {
        return periodoOrbital;
    }

    public String getRotacion() {
        return periodoRotacion;
    }

    public String getRotacionOrbital() {
        return radioOrbital;
    }

    public int getNumSatelites() {
        return numSatelites;
    }

    public Circle getPlaneta() {
        return planeta;
    }

    public Circle getOrbita() {
        return orbita;
    }

    public Timeline getTimeline() {
        return timeline;
    }

    public void setTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}