package View;

import model.horario; // Ajusta a Horario/horario según tu archivo
import java.util.List;
import java.util.Scanner;

public class HorarioView {
    private Scanner sc = new Scanner(System.in);

    public int mostrarMenuHorarios() {
        System.out.println("\n========================================");
        System.out.println("          GESTIÓN DE HORARIOS           ");
        System.out.println("========================================");
        System.out.println("1. Listar todos los tramos horarios");
        System.out.println("2. Registrar nuevo tramo horario");
        System.out.println("3. Eliminar tramo horario por ID");
        System.out.println("0. Volver al Menú Principal");
        System.out.println("========================================");
        System.out.print("Selecciona una opción: ");

        if (!sc.hasNextInt()) {
            System.out.println("Debes introducir un número válido.");
            sc.nextLine();
            return -1;
        }
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    public void mostrarListaHorarios(List<horario> lista) {
        System.out.println("\n--- LISTADO DE TRAMOS HORARIOS ---");
        if (lista.isEmpty()) {
            System.out.println("No hay horarios registrados.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    public String[] pedirDatosHorario() {
        System.out.println("\n--- REGISTRAR NUEVO HORARIO ---");
        System.out.print("ID del recurso asociado: ");
        String idRecurso = sc.nextLine();
        System.out.print("Día de la semana (ej: Lunes): ");
        String dia = sc.nextLine();
        System.out.print("Hora inicio (HH:MM:SS): ");
        String horaI = sc.nextLine();
        System.out.print("Hora fin (HH:MM:SS): ");
        String horaF = sc.nextLine();

        return new String[]{idRecurso, dia, horaI, horaF};
    }

    public int pedirIdHorario() {
        System.out.print("Introduce el ID del horario: ");
        while (!sc.hasNextInt()) {
            System.out.print("⚠️ Introduce un ID numérico: ");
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