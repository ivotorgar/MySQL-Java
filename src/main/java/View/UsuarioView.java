package View;

import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Vista de Usuarios.
 * Gestiona la interfaz de consola para usuarios.
 * Aplica polimorfismo para manejar las subclases de 'Usuario'
 */

public class UsuarioView {
    private Scanner sc = new Scanner(System.in);

    /**
     * Menú principal del módulo de usuarios.
     */

    public int mostrarMenuUsuarios() {
        System.out.println("\nGESTIÓN DE USUARIOS (RESERVAS)");
        System.out.println("===============================");
        System.out.println("1. Listar todos los usuarios");
        System.out.println("2. Insertar nuevo usuario (Especializado)");
        System.out.println("3. Eliminar usuario por Email");
        System.out.println("4. Probar Login");
        System.out.println("0. Volver al Menú Principal");
        System.out.print("Elige opcion: ");

        if (!sc.hasNextInt()) {
            System.out.println("Debes introducir un número.");
            sc.nextLine();
            return -1;
        }
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    public void mostrarLista(List<Usuario> lista) {
        System.out.println("\n--- LISTA DE USUARIOS ---");
        if (lista.isEmpty()) {
            System.out.println("No hay usuarios registrados.");
        } else {
            // Gracias a que Usuario es la clase padre, podemos imprimir
            // tanto Administradores como UsuariosNormales por igual.
            lista.forEach(System.out::println);
        }
    }

    /**
     * Factory Method: Captura datos comunes y decide qué
     * objeto instanciar según la elección del usuario (Admin o Normal).
     */

    public Usuario pedirDatosNuevoUsuario() {
        System.out.println("\n--- ALTA DE USUARIO ---");
        System.out.print("Correo electrónico: ");
        String correo = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();
        LocalDate fecha = leerFecha("Fecha de nacimiento (dd/mm/aaaa): ");

        System.out.print("¿Es Administrador? (S/N): ");
        String tipo = sc.nextLine().trim().toLowerCase();

        // Lógica polimórfica:
        if (tipo.equals("s")) {
            System.out.print("Teléfono de guardia: ");
            String telGuardia = sc.nextLine();
            return new Administrador(correo, pass, nombre, fecha, telGuardia);
        } else {
            System.out.print("Dirección: ");
            String dir = sc.nextLine();
            System.out.print("Teléfono móvil: ");
            String movil = sc.nextLine();
            System.out.print("Nombre de archivo de fotografía: ");
            String foto = sc.nextLine();
            return new UsuarioNormal(correo, pass, nombre, fecha, dir, movil, foto);
        }
    }

    // Métodos auxiliares de captura segura:
    public String pedirCorreo() {
        System.out.print("Introduzca el correo electrónico: ");
        return sc.nextLine();
    }

    public String pedirPassword() {
        System.out.print("Contraseña: ");
        return sc.nextLine();
    }

    public boolean confirmarAccion(String mensaje) {
        System.out.print(mensaje + " (S/N): ");
        return sc.nextLine().trim().toLowerCase().equals("s");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Validador de fechas
     */

    public LocalDate leerFecha(String mensaje) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate fecha = null;
        boolean valido = false;
        do {
            System.out.print(mensaje);
            String entrada = sc.nextLine();
            try {
                fecha = LocalDate.parse(entrada, formatter);
                valido = true;
            } catch (DateTimeParseException e) {
                System.out.println("Formato incorrecto. Use dd/mm/yyyy");
            }
        } while (!valido);
        return fecha;
    }
}