package com.example.interfacesworkspaceut5.UT4_FXML.AF_Instalador;

import java.util.List;

public class Configuration {
    private String lang;
    private Boolean aceptaTerminos;
    private String tipoInstalacion;
    private List<Boolean> components;
    private String directory;

    public Configuration() {
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public List<Boolean> getComponents() {
        return components;
    }

    public void setComponents(List<Boolean> components) {
        this.components = components;
    }

    public String getDirectory() {
        return directory;
    }

    public void setDirectory(String directory) {
        this.directory = directory;
    }

    public Boolean getAceptaTerminos() {
        return aceptaTerminos;
    }

    public void setAceptaTerminos(Boolean aceptaTerminos) {
        this.aceptaTerminos = aceptaTerminos;
    }

    public String getTipoInstalacion() {
        return tipoInstalacion;
    }

    public void setTipoInstalacion(String tipoInstalacion) {
        this.tipoInstalacion = tipoInstalacion;
    }
}
