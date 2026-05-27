package View;

import java.util.Scanner;

public class ConsolaView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenuPrincipal() {
        System.out.println("\n========================================");
        System.out.println("      SISTEMA DE RESERVAS - DAW         ");
        System.out.println("========================================");
        System.out.println("1. Gestión de Usuarios");
        System.out.println("2. Gestión de Recursos");
        System.out.println("3. Gestión de Horarios");
        System.out.println("4. Gestión de Reservas");
        System.out.println("0. Salir de la aplicación");
        System.out.println("========================================");
        System.out.print("Selecciona una opción: ");

        while (!scanner.hasNextInt()) {
            System.out.print("⚠️ Por favor, introduce un número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public void mostrarMensajeDespedida() {
        System.out.println("👋 ¡Gracias por usar el sistema de reservas! Saliendo...");
    }

    public void mostrarOpcionNoValida() {
        System.out.println("❌ Opción no válida. Inténtalo de nuevo.");
    }
}