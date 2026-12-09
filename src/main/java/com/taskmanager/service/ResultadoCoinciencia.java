package com.taskmanager.service;

import com.taskmanager.model.*;
public class ResultadoCoinciencia {
    private Task tarea;
    private int coincidencia;

    public ResultadoCoinciencia (Task t, int c){
        this.tarea= t;
        this.coincidencia = c;
    
    }
    public int darCoincidencia(){
        return this.coincidencia;
    }

    public Task darTarea(){
        return this.tarea;
    }
}
