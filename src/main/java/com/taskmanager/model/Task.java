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

    public void ActualizarDescripcion (String d){
        this.descripcion = d;

    }

    public void ActualizarTitulo (String t){
        this.titulo = t;
    
    }

    public void ActualizarId (long id){
        this.id = id;

    }

    public void ActualizarPrioridad (Prioridad p){
        this.prioridad = p;

    }

    public void ActualizarEstado (Estado e){
        this.estado = e;

    }

    public void ActualizarFechaLimite (LocalDate f){
        this.fechaLimite = f;
    }

    public Long DarId (){
        return this.id;

    }

    public String DarTitulo(){
        return this.titulo;

    }

    public String DarDescripcion (){
        return this.descripcion;

    }

    public Prioridad DarPrioridad (){
        return this.prioridad;

    }

    public Estado DarEstado (){
        return this.estado;

    }

    public LocalDate DarFechaLimite (){
        return this.fechaLimite;

    }
    public Prioridad DarPrioridadEfectiva () {
        return this.prioridadEfectiva;

    }

}
