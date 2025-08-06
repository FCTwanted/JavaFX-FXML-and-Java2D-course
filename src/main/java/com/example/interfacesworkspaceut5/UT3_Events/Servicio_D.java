package com.example.interfacesworkspaceut5.UT3_Events;

import javafx.concurrent.Service;
import javafx.concurrent.Task;

public class Servicio_D extends Service<String> {

    @Override
    protected Task<String> createTask() {
        return new Task<String>() {
            @Override
            protected String call() throws Exception {
                Thread.sleep(3000);
                String string1 = new String("Proceso 1");
                return string1;
            }
        };
    }
}
