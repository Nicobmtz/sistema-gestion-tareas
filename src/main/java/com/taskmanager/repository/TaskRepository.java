package com.taskmanager.repository;

import com.taskmanager.model.Task;
import com.taskmanager.exceptions.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private List<Task> repositorio;
    
 
    public TaskRepository() {
        this.repositorio = new ArrayList<>();
    }

    public void AgregarTarea(Task t){
        this.repositorio.add(t);
    }

    public void EliminarTarea(Task t){
        this.repositorio.remove(t);
    }

    public List<Task> DarRepositorio(){
        return this.repositorio;
    }

    public Task DarTareaPorId(Long id){
        for (Task t : this.repositorio){
            if (t.darId().equals(id)){
                return t;
            }
        }
        throw new IdInvalidoException ("No existe una tarea con el ID ingresado");
    }

    public Task DarTarea(int i){
        if (i > this.repositorio.size()){
            throw new IndexOutOfBoundsException("La posición ingresada es invalida");
        } else{
            return this.repositorio.get(i) ;
        }
    }

    public void ActualizarTarea (Task t){
        for (int i = 0; i<this.repositorio.size(); i++){
            if (this.repositorio.get(i).darId().equals(t.darId())){
                this.repositorio.set(i,t);
                break;
            }
        }
    }

    public int Longitud (){
        return this.repositorio.size();
    }

}