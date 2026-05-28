package View;

import model.Recurso;
import java.util.List;
import java.util.Scanner;

/**
 * Clase de Presentacion.
 * Su objetivo es exclusivamente interactuar con el usuario a través de la consola.
 */

public class RecursoView {
    private Scanner sc = new Scanner(System.in);

    /**
     * Muestra el menú de gestión de recursos.
     */
    public int mostrarMenuRecursos() {
        System.out.println("\n========================================");
        System.out.println("          GESTIÓN DE RECURSOS           ");
        System.out.println("========================================");
        System.out.println("1. Listar todos los recursos");
        System.out.println("2. Registrar nuevo recurso");
        System.out.println("3. Eliminar recurso por ID");
        System.out.println("0. Volver al Menú Principal");
        System.out.println("========================================");
        System.out.print("Selecciona una opción: ");

        // Validación de entrada
        if (!sc.hasNextInt()) {
            System.out.println("❌ Debes introducir un número válido.");
            sc.nextLine();
            return -1;
        }
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }


     // Muestra los recursos Listados
    public void mostrarListaRecursos(List<Recurso> lista) {
        System.out.println("\n--- LISTADO DE RECURSOS DEL SISTEMA ---");
        if (lista.isEmpty()) {
            System.out.println("No hay recursos registrados en la base de datos.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    public int pedirIdRecurso() {
        System.out.print("Introduce el ID del recurso: ");
        while (!sc.hasNextInt()) {
            System.out.print("Por favor, introduce un número válido: ");
            sc.next();
        }
        return sc.nextInt();
    }

    // Pedir datos del nuevo recurso
    public Recurso pedirDatosNuevoRecurso() {
        System.out.println("\n--- ALTA DE NUEVO RECURSO ---");
        System.out.print("Nombre del recurso (ej: Aula 204, Portátil HP): ");
        String nombre = sc.nextLine();

        System.out.print("Descripción / Características: ");
        String descripcion = sc.nextLine();
        return new Recurso(0, nombre, descripcion);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

}