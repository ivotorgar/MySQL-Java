package View;

import java.util.Scanner;

/**
 * Clase de Vista Principal.
 * Es la cara de la aplicación. Su única responsabilidad es mostrar el menú
 * raíz y capturar la navegación del usuario.
 */

public class ConsolaView {
    private Scanner scanner = new Scanner(System.in);

    /**
     * Muestra el menú principal y devuelve la opción elegida.
     */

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

        // Validación que asegura que el programa no rompa si el usuario
        // escribe letras en lugar de números.
        while (!scanner.hasNextInt()) {
            System.out.print("Por favor, introduce un número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    public void mostrarMensajeDespedida() {
        System.out.println("¡Gracias por usar el sistema de reservas! Saliendo...");
    }

    public void mostrarOpcionNoValida() {
        System.out.println("❌ Opción no válida. Inténtalo de nuevo.");
    }
}