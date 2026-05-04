package View;

import dao.UsuarioDAO;
import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class UsuarioView {

    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Scanner sc = new Scanner(System.in);
        int opcion = 0;

        do {
            menu();
            System.out.print("Elige opcion: ");
            if (!sc.hasNextInt()) {
                System.out.println("Debes introducir un número.");
                sc.nextLine();
                continue;
            }
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 0:
                    System.out.println("Fin del programa.");
                    break;
                case 1:
                    System.out.println("\n--- LISTA DE USUARIOS ---");
                    List<Usuario> lista = usuarioDAO.listarTodos();
                    lista.forEach(System.out::println);
                    break;
                case 2:
                    insertarNuevoUsuario(sc, usuarioDAO);
                    break;
                case 3:
                    eliminarUsuario(sc, usuarioDAO);
                    break;
                case 4:
                    probarLogin(sc, usuarioDAO);
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    public static void menu() {
        System.out.println("\nGESTIÓN DE USUARIOS (RESERVAS)");
        System.out.println("===============================");
        System.out.println("0. Salir");
        System.out.println("1. Listar todos los usuarios");
        System.out.println("2. Insertar nuevo usuario (Especializado)");
        System.out.println("3. Eliminar usuario por Email");
        System.out.println("4. Probar Login");
    }

    private static void insertarNuevoUsuario(Scanner sc, UsuarioDAO dao) {
        System.out.println("\n--- ALTA DE USUARIO ---");
        System.out.print("Correo electrónico: ");
        String correo = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();
        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine();
        LocalDate fecha = leerFecha(sc, "Fecha de nacimiento (dd/mm/aaaa): ");

        System.out.print("¿Es Administrador? (S/N): ");
        String tipo = sc.nextLine().trim().toLowerCase();

        if (tipo.equals("s")) {
            // Datos de Administrador
            System.out.print("Teléfono de guardia: ");
            String telGuardia = sc.nextLine();
            Administrador admin = new Administrador(correo, pass, nombre, fecha, telGuardia);
            dao.insertarAdministrador(admin);
        } else {
            // Datos de Usuario Normal
            System.out.print("Dirección: ");
            String dir = sc.nextLine();
            System.out.print("Teléfono móvil: ");
            String movil = sc.nextLine();
            System.out.print("Nombre de archivo de fotografía: ");
            String foto = sc.nextLine();

            UsuarioNormal un = new UsuarioNormal(correo, pass, nombre, fecha, dir, movil, foto);
            dao.insertarUsuarioNormal(un);
        }
    }

    private static void eliminarUsuario(Scanner sc, UsuarioDAO dao) {
        System.out.print("Introduzca el correo del usuario a eliminar: ");
        String correo = sc.nextLine();
        System.out.print("¿Está seguro de que desea eliminar este usuario y todo su perfil? (S/N): ");
        if (sc.nextLine().trim().toLowerCase().equals("s")) {
            dao.borrar(correo);
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    private static void probarLogin(Scanner sc, UsuarioDAO dao) {
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        Usuario u = dao.login(email, pass);
        if (u != null) {
            System.out.println("¡Bienvenido, " + u.getNombre() + "! Tipo: " + u.getTipoUsuario());
        } else {
            System.out.println("Credenciales incorrectas.");
        }
    }

    public static LocalDate leerFecha(Scanner sc, String mensaje) {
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