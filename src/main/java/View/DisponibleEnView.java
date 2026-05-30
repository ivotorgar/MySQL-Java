package View;

import model.DisponibleEn;
import java.util.List;
import java.util.Scanner;

/**
 * Clase Presentación.
 * Su única responsabilidad es interactuar a través de la consola:
 * mostrar información y recoger entradas.
 */

public class DisponibleEnView {
    private Scanner sc = new Scanner(System.in);

    /**
     * Muestra el menú de opciones del módulo de disponibilidad.
     */

    public int mostrarMenuDisponibilidad() {
        System.out.println("\n========================================");
        System.out.println("        DISPONIBILIDAD    ");
        System.out.println("========================================");
        System.out.println("1. Listar todas las disponibilidades");
        System.out.println("2. Asignar un recurso a un horario");
        System.out.println("3. Eliminar una disponibilidad por ID");
        System.out.println("0. Volver al Menú Principal");
        System.out.println("========================================");
        System.out.print("Selecciona una opción: ");

        // Validación básica: la entrada tiene que ser obligatoriamente un número para evitar errores de ejecución.
        if (!sc.hasNextInt()) {
            System.out.println("❌ Debes introducir un número válido.");
            sc.nextLine();
            return -1;
        }
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    /**
     * Muestra la lista de disponibilidades recibida desde el controlador.
     */

    public void mostrarListaDisponibilidad(List<DisponibleEn> lista) {
        System.out.println("\n--- DISPONIBILIDADES ---");
        if (lista.isEmpty()) {
            System.out.println("No hay ninguna asignación de disponibilidad registrada.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    public int pedirIdRecurso() {
        System.out.print("Introduce el ID del Recurso: ");
        while (!sc.hasNextInt()) {
            System.out.print(" Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public int pedirIdHorario() {
        System.out.print("Introduce el ID del Horario/Tramo: ");
        while (!sc.hasNextInt()) {
            System.out.print("Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public int pedirIdDisponibilidad() {
        System.out.print("Introduce el ID de la disponibilidad a eliminar: ");
        while (!sc.hasNextInt()) {
            System.out.print("Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}