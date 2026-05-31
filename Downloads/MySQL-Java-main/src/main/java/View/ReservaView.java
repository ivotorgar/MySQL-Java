package View;

import model.Reserva;
import model.horario;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Vista de Reservas.
 * Ajustada para ofrecer una experiencia de usuario limpia y sin errores automáticos.
 */
public class ReservaView {
    private Scanner sc = new Scanner(System.in);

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
            sc.nextLine();
            return -1;
        }
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    public void mostrarListaReservas(List<Reserva> lista) {
        System.out.println("\n--- LISTADO DE RESERVAS ACTIVAS ---");
        if (lista.isEmpty()) {
            System.out.println("No hay ninguna reserva registrada.");
        } else {
            lista.forEach(System.out::println);
        }
    }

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

    public int pedirFranjaHoraria(List<horario> horarios) {
        if (horarios.isEmpty()) {
            System.out.println("❌ No hay horarios disponibles.");
            return -1;
        }

        System.out.println("----------------------------------------");
        System.out.println("Selecciona una franja horaria:");
        for (int i = 0; i < horarios.size(); i++) {
            horario h = horarios.get(i);
            System.out.println((i + 1) + ". " + h.getHoraInicio() + " a " + h.getHoraFin());
        }
        System.out.print("Introduce el número de la opción deseada: ");

        if (sc.hasNextInt()) {
            int seleccion = sc.nextInt();
            sc.nextLine(); // Limpiamos buffer
            if (seleccion >= 1 && seleccion <= horarios.size()) {
                return horarios.get(seleccion - 1).getId();
            }
        } else {
            sc.nextLine();
        }
        System.out.println("❌ Opción no válida.");
        return -1;
    }

    public String pedirMotivoReserva() {
        System.out.print("Introduce el motivo de la reserva: ");
        return sc.nextLine().trim();
    }

    public LocalDate pedirFechaReserva() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            System.out.print("Introduce la fecha de la reserva (dd/mm/aaaa): ");
            String entrada = sc.nextLine();
            try {
                return LocalDate.parse(entrada, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("❌ Formato incorrecto. Usa el formato dd/mm/aaaa.");
            }
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}