package com.taskmanager.service;

import com.taskmanager.repository.TaskRepository;
import com.taskmanager.exceptions.*;
import com.taskmanager.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.HashSet;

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

    public ArrayList<Task> darTareasPorEstado (Estado e){
        ArrayList <Task> tareasEstado = new ArrayList<>();
        for (Task t : this.repositorio.darRepositorio()){
            if(t.darEstado().equals(e)){
                tareasEstado.add(t);
            }
        }
        return tareasEstado;
    }

    public ArrayList<Task> buscarPorPalabraClave(String palabraClave) {
        if (palabraClave == null || palabraClave.isBlank()) {
            throw new PalabaClaveInvalidaException("La palabra clave no puede estar vacía");
        }
        ArrayList<ResultadoCoinciencia> resultados = buscarCoincidencias(palabraClave);
        if (resultados.isEmpty()) {
            return new ArrayList<>();
        }
        ArrayList<ResultadoCoinciencia> ordenados = ordenarCoincidencias(resultados);
        ArrayList<Task> tareasEncontradas = new ArrayList<>();
        for (ResultadoCoinciencia r : ordenados) {
            tareasEncontradas.add(r.darTarea());
        }
        return tareasEncontradas;
    }

    public ArrayList<ResultadoCoinciencia> buscarCoincidencias (String palabraClave){
        return darTodasLasTareas().stream()
        .map(t -> new ResultadoCoinciencia(t, asignarCoincidencia(t, palabraClave)))
        .filter(r -> r.darCoincidencia()>0)
        .collect(Collectors.toCollection(ArrayList :: new));
    }

    private int asignarCoincidencia(Task t, String palabraClave){
        int coincidencia = 0;
        palabraClave = palabraClave.trim().toUpperCase(Locale.ROOT);
        Set<String> palabrasBuscar = new HashSet<>();

        for (String palabra : palabraClave.split("[\\s\\p{Punct}]+")) {
            palabrasBuscar.add(palabra);
        }
        String[] palabrasTitutlo= t.darTitulo().toUpperCase(Locale.ROOT).split ("[\\s\\p{Punct}]+");
        for (String clave : palabrasBuscar) {
            for (String s : palabrasTitutlo) {
                if (s.equals(clave)){
                    coincidencia += 3;
                }else if(s.contains(clave)){
                    coincidencia ++;                    
                }
            }            
        }
        return coincidencia;
    }

    public ArrayList<ResultadoCoinciencia> ordenarCoincidencias(ArrayList<ResultadoCoinciencia> resultados) {
        return resultados.stream()
                .sorted(Comparator.comparingInt(ResultadoCoinciencia::darCoincidencia).reversed())
                .collect(Collectors.toCollection(ArrayList::new));
    }











}
