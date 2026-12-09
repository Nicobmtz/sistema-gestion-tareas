package com.taskmanager;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.taskmanager.exceptions.*;
import com.taskmanager.model.*;
import com.taskmanager.repository.TaskRepository;
import com.taskmanager.service.TaskService;


public class Main {

    private static TaskService servidor; 
    private static TaskRepository repositorio;
    
    
public static void main(String[] args) {
    repositorio = new TaskRepository();
    servidor = new TaskService(repositorio);
    Scanner scanner = new Scanner(System.in);

    boolean salir = false;

    while (!salir) {
        System.out.println("\n===== TASK MANAGER =====");
        System.out.println("1. Crear tarea");
        System.out.println("2. Buscar tarea");
        System.out.println("3. Mostrar todas las tareas");
        System.out.println("4. Buscar tareas por estado");
        System.out.println("5. Buscar tareas por palabra clave");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1:
                String titulo = obtenerTitulo(scanner);
                LocalDate fechaLimite = obtenerFecha(scanner);
                Prioridad p = obtenerPrioridad(scanner);

                crearTarea(scanner, titulo, fechaLimite, p);
                break;

            case 2:
                try {
                    Task tarea = buscarTarea(scanner);
                    imprimirTarea(tarea);

                } catch (IdInvalidoException e) {
                    System.out.println(e.getMessage());

                } catch (InputMismatchException e) {
                    System.out.println("El ID debe ser un número válido.");
                    scanner.nextLine();
                }
                break;
            
            case 3:
                List <Task> tareas = darTodasLasTareas();
                for (Task t : tareas) {
                    imprimirTarea(t);
                    
                }
                break;
            
            case 4:
                Estado e = obtenerEstado(scanner);
                List <Task> tareasEstado = darTareasConEstado(e);
                for (Task t : tareasEstado) {
                    imprimirTarea(t);
                }
                break;
        
            case 5:
                System.out.print("Ingrese una palabra clave: ");
                String palabraClave = scanner.nextLine();

                try {
                    List<Task> resultados = servidor.buscarPorPalabraClave(palabraClave);

                    if (resultados.isEmpty()) {
                        System.out.println("No se encontraron tareas coincidentes.");
                    } else {
                        for (Task t : resultados) {
                            imprimirTarea(t);
                        }
                    }

                } catch (PalabaClaveInvalidaException exc) {
                    System.out.println(exc.getMessage());
                }
                break;

            case 0:
                System.out.println("¡Hasta luego!");
                salir = true;
                break;

            default:
                System.out.println("Opción inválida. Intente nuevamente.");
                break;
        }
    }

    scanner.close();
}


    private static String obtenerTitulo (Scanner scan){
       System.out.print("Ingrese el título: ");
            String titulo = scan.nextLine();
        return titulo;
    }

    private static LocalDate obtenerFecha(Scanner scan){
        DateTimeFormatter formato = DateTimeFormatter
        .ofPattern("d/M/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);
        boolean fechaValida = false;
        LocalDate fecha = null;

        while (!fechaValida) {

            System.out.print("Ingrese la fecha (dd/MM/yyyy): ");
            String entrada = scan.nextLine();

            try {
                fecha = LocalDate.parse(entrada, formato);
                fechaValida = true;

            } catch (DateTimeParseException e) {

                System.out.println("Formato de fecha inválido. Intente nuevamente.");

            }
        }
        return fecha;
    }
        
    private static Prioridad obtenerPrioridad (Scanner scan){
        Prioridad p = null;
        boolean prioridadValida= false;
        while (!prioridadValida){
            try{
                System.out.print("Ingrese la prioridad (ALTA, MEDIA, BAJA): ");
                String prioridad = scan.nextLine();
                p = Prioridad.valueOf(prioridad.trim().toUpperCase());
                prioridadValida = true;
            }catch (IllegalArgumentException e) {
                System.out.println("Prioridad inválida. Ingrese ALTA, MEDIA o BAJA.");
            }
        }
         return p; 
            
    }

    private static void crearTarea(Scanner scan, String titulo, LocalDate fechaLimite, Prioridad p){
        boolean tareaCreada= false;
        while(!tareaCreada){
            try {
                servidor.crearTarea(titulo, fechaLimite, p);
                 System.out.println("La tarea ha sido creada con exito");
                tareaCreada = true;
            } catch (TituloInvalidoException | TituloDuplicadoException e) {
                System.out.println(e.getMessage());
                titulo = obtenerTitulo(scan);
            } catch (FechaInvalidaException e){
                System.out.println(e.getMessage());
                fechaLimite= obtenerFecha(scan);
            } 
        }
    }

    public static Task buscarTarea(Scanner scanner) {
        System.out.print("Ingrese el ID de la tarea: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        return servidor.darTarea(id);
    }

    public static void imprimirTarea(Task tarea) {
        System.out.println("===== DATOS DE LA TAREA =====");
        System.out.println("ID: " + tarea.darId());
        System.out.println("Título: " + tarea.darTitulo());
        System.out.println("Descripcion: " + tarea.darDescripcion());
        System.out.println("Fecha límite: " + tarea.darFechaLimite());
        System.out.println("Estado: " + tarea.darEstado());
        System.out.println("Prioridad: " + tarea.darPrioridad());
    }

    public static List<Task> darTodasLasTareas(){
        return servidor.darTodasLasTareas();
    }

    public static Estado obtenerEstado(Scanner scan){
        Estado e = null;
        boolean estadoValida= false;
        while (!estadoValida){
            try{
                System.out.print("Ingrese el estado de la tarea que busca (PENDIENTE, COMPLETA, EN PROCESO, VENCIDA): ");
                String estado = scan.nextLine();
                e = Estado.valueOf(estado.trim().toUpperCase());
                estadoValida = true;
            }catch (IllegalArgumentException exc) {
                System.out.println("Estado de tarea inválido. Ingrese estado: COMPLETA, EN PROCESO, PENDIENTE, VENCIDA");
            }
        }
         return e; 
    }

    public static List<Task> darTareasConEstado(Estado e){
        return servidor.darTareasPorEstado(e);
    }   

    }





    








