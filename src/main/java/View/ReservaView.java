package View;

import model.Reserva;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Vista de Reservas.
 * Se encarga de la interfaz de usuario en consola para la gestión de reservas.
 * Implementa validaciones robustas para asegurar que los datos introducidos
 * tengan el formato correcto antes de llegar al controlador.
 */

public class ReservaView {
    private Scanner sc = new Scanner(System.in);

    /**
     * Muestra el menú interactivo para el usuario.
     */

    public int mostrarMenuReservas() {
        System.out.println("\n========================================");
        System.out.println("          GESTIÓN DE RESERVAS           ");
        System.out.println("========================================");
        System.out.println("1. Listar todas las reservas");
        System.out.println("2. Realizar una nueva reserva");
        System.out.println("3. Anular una reserva por ID");
        System.out.println("0. Volver al Menú Principal");
        System.out.println("========================================");
        System.out.print("Selecciona una opción: ");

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
     * Muestra la lista de reservas.
     * Si no hay elementos, informa al usuario.
     */

    public void mostrarListaReservas(List<Reserva> lista) {
        System.out.println("\n--- LISTADO DE RESERVAS ACTIVAS ---");
        if (lista.isEmpty()) {
            System.out.println("No hay ninguna reserva registrada en el sistema.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    // Métodos de captura de datos:
    // Centralizan la recolección de información. Cada uno valida que el tipo de dato
    // sea coherente con lo que espera la base de datos.

    public String pedirEmailUsuario() {
        System.out.print("Introduce el Email del usuario que reserva: ");
        return sc.nextLine().trim();
    }

    public int pedirIdRecurso() {
        System.out.print("Introduce el ID del recurso a reservar: ");
        while (!sc.hasNextInt()) {
            System.out.print("⚠️ Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public int pedirIdHorario() {
        System.out.print("Introduce el ID del tramo horario: ");
        while (!sc.hasNextInt()) {
            System.out.print("⚠️ Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public int pedirIdReserva() {
        System.out.print("Introduce el ID de la reserva a anular: ");
        while (!sc.hasNextInt()) {
            System.out.print("⚠️ Introduce un ID numérico válido: ");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        return id;
    }

    public String pedirIdUsuario() {
        System.out.print("Introduce el ID o Email del usuario: ");
        return sc.next();
    }

    /**
     * Gestión de fechas:
     */
    public LocalDate pedirFechaReserva() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {
            System.out.print("Introduce la fecha de la reserva (dd/mm/aaaa): ");
            try {
                return LocalDate.parse(sc.nextLine(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println(" Formato incorrecto. Usa dd/mm/yyyy (ej: 27/05/2026)");
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}