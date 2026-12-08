package com.taskmanager.service;

import com.taskmanager.repository.TaskRepository;
import com.taskmanager.exceptions.FechaInvalidaException;
import com.taskmanager.exceptions.TituloDuplicadoException;
import com.taskmanager.exceptions.TituloInvalidoException;
import com.taskmanager.model.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TaskService {

    private TaskRepository repositorio;
    private long siguienteId = 0;

    public TaskService (TaskRepository r){
        this.repositorio = r;

    }

    public Task crearTarea (String t, LocalDate fecha, Prioridad p) {
        t= t.toUpperCase();
        validadTitulo(t);
        validarTituloUnico(t);
        validarFecha(fecha);
        siguienteId ++;
        Task tarea = new Task(t,fecha,p,siguienteId);
        Estado estado = Estado.PENDIENTE;
        tarea.actualizarEstado(estado);
        tarea.actualizarDescripcion("sin descripción");
        this.repositorio.AgregarTarea(tarea);
        return  tarea;
    
    }

    private void validarFecha(LocalDate fecha) {
        if (fecha == null || fecha.isBefore(LocalDate.now())){
        throw new FechaInvalidaException("La fecha limite no puede ser anterior a la fecha actual");
        }
    }

    private void validarTituloUnico(String t) {
        for (int i= 0; i < this.repositorio.Longitud(); i++){
            if (this.repositorio.DarTarea(i).darTitulo().equals (t)){
                throw new TituloDuplicadoException("Ya existe una tarea con el titulo ingresado. Por favor, ingrese un titulo distinto");
            }
        }
    }
        

    private void validadTitulo(String t) {
       if (t == null || t.isBlank()){
        throw new TituloInvalidoException("El titulo no puede estar vacio. Por favor ingrese un título válido");
       }
    }

    public Task darTarea (Long id){
        return this.repositorio.DarTareaPorId(id);

    }
    public ArrayList<Task> darTodasLasTareas(){
        ArrayList <Task> tareas= new ArrayList<>();
        for (Task t : this.repositorio.darRepositorio()) {
            tareas.add(t);       
        }
        return tareas;
    }

    public ArrayList <Task> darTareasPorEstado (Estado e){
        ArrayList <Task> tareasEstado = new ArrayList<>();
        for (Task t : this.repositorio.darRepositorio()){
            if(t.darEstado().equals(e)){
                tareasEstado.add(t);
            }
        }
        return tareasEstado;
    }
}
