package com.taskmanager.model;

import java.time.LocalDate;

public class Task {
    private Long id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaLimite;
    private Prioridad prioridad;
    private Estado estado;
    private Prioridad prioridadEfectiva;

    public Task (String t, LocalDate fecha, Prioridad p, Long id){
        this.id = id;
        this.titulo = t;
        this.fechaLimite = fecha;
        this.prioridad = p;
        this.prioridadEfectiva = p;
        this.estado = Estado.PENDIENTE;

    }

    public void actualizarDescripcion (String d){
        this.descripcion = d;

    }

    public void actualizarTitulo (String t){
        this.titulo = t;
    
    }

    public void actualizarId (long id){
        this.id = id;

    }

    public void actualizarPrioridad (Prioridad p){
        this.prioridad = p;

    }

    public void actualizarEstado (Estado e){
        this.estado = e;

    }

    public void actualizarFechaLimite (LocalDate f){
        this.fechaLimite = f;
    }

    public Long darId (){
        return this.id;

    }

    public String darTitulo(){
        return this.titulo;

    }

    public String darDescripcion (){
        return this.descripcion;

    }

    public Prioridad darPrioridad (){
        return this.prioridad;

    }

    public Estado darEstado (){
        return this.estado;

    }

    public LocalDate darFechaLimite (){
        return this.fechaLimite;

    }
    public Prioridad darPrioridadEfectiva () {
        return this.prioridadEfectiva;

    }

}
