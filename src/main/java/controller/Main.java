package controller;

import dao.RecursoDAO;
import dao.UsuarioDAO;
import model.Administrador; // Nuevo import
import model.Recurso;
import model.Usuario;
import model.UsuarioNormal; // Nuevo import

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioDAO uDao = new UsuarioDAO();
        RecursoDAO rDao = new RecursoDAO();

        System.out.println("=== SISTEMA DE RESERVAS ===");
        System.out.println("COMANDOS: usuarios, recursos, salir");

        while (true) {
            System.out.print("\nMenu Principal > ");
            String cmd = sc.nextLine().toLowerCase().trim();

            if (cmd.equals("salir")) break;

            // --- SECCIÓN USUARIOS ---
            if (cmd.equals("usuarios")) {
                System.out.println("Opciones: añadir, iniciar, ver usuarios, eliminar cuenta");
                System.out.print("> ");
                String subCmd = sc.nextLine().toLowerCase().trim();

                if (subCmd.equals("añadir")) {
                    try {
                        System.out.print("Nombre: ");
                        String nom = sc.nextLine();
                        System.out.print("Correo: ");
                        String cor = sc.nextLine();
                        System.out.print("Pass: ");
                        String ps = sc.nextLine();
                        System.out.print("Fecha (AAAA-MM-DD): ");
                        LocalDate fec = LocalDate.parse(sc.nextLine());

                        System.out.println("Tipo de usuario: 1. Administrador | 2. Normal");
                        System.out.print("> ");
                        String tipoOp = sc.nextLine();

                        if (tipoOp.equals("1")) {
                            System.out.print("Teléfono de Guardia: ");
                            String telG = sc.nextLine();
                            uDao.insertarAdministrador(new Administrador(cor, ps, nom, fec, telG));
                        } else {
                            System.out.print("Dirección: ");
                            String dir = sc.nextLine();
                            System.out.print("Teléfono Móvil: ");
                            String telM = sc.nextLine();
                            System.out.print("Ruta de Fotografía: ");
                            String foto = sc.nextLine();
                            uDao.insertarUsuarioNormal(new UsuarioNormal(cor, ps, nom, fec, dir, telM, foto));
                        }
                    } catch (Exception e) {
                        System.out.println("Error en los datos ingresados.");
                    }

                } else if (subCmd.equals("iniciar")) {
                    System.out.print("Correo: ");
                    String cor = sc.nextLine();
                    System.out.print("Pass: ");
                    String ps = sc.nextLine();
                    Usuario u = uDao.login(cor, ps);
                    if (u != null) {
                        System.out.println("✅ Bienvenido " + u.getNombre() + " (" + u.getTipo() + ")");
                    } else {
                        System.out.println("Datos incorrectos.");
                    }

                } else if (subCmd.equals("ver usuarios")) {
                    List<Usuario> listaU = uDao.listarTodos();
                    if (listaU.isEmpty()) System.out.println("No hay usuarios registrados.");
                    for (Usuario u : listaU) {
                        System.out.println("- " + u.getNombre() + " [" + u.getCorreo() + "] Tipo: " + u.getTipo());
                    }

                } else if (subCmd.equals("eliminar cuenta")) {
                    System.out.print("Correo a borrar: ");
                    String correoABorrar = sc.nextLine();
                    uDao.borrar(correoABorrar);
                }
            }

            // --- SECCIÓN RECURSOS  ---
            else if (cmd.equals("recursos")) {
                boolean volver = false;
                while (!volver) {
                    System.out.println("\n--- GESTIÓN DE RECURSOS ---");
                    System.out.println("1 - Alta de un recurso");
                    System.out.println("2 - Baja de un recurso");
                    System.out.println("3 - Modificar recurso");
                    System.out.println("4 - Listar todos los recursos");
                    System.out.println("5 - Buscar por nombre");
                    System.out.println("0 - Salir");

                    System.out.print("Seleccione opción: ");
                    String opcion = sc.nextLine();

                    switch (opcion) {
                        case "1":
                            System.out.print("Nombre recurso: ");
                            String n = sc.nextLine();
                            System.out.print("Descripción: ");
                            String d = sc.nextLine();
                            rDao.insertar(n, d);
                            break;

                        case "2":
                            try {
                                System.out.print("ID a borrar: ");
                                int idBaja = Integer.parseInt(sc.nextLine());
                                rDao.borrar(idBaja);
                            } catch (Exception e) {
                                System.out.println("ID no válido.");
                            }
                            break;

                        case "3":
                            try {
                                System.out.print("ID del recurso a modificar: ");
                                int idMod = Integer.parseInt(sc.nextLine());
                                System.out.print("Nuevo nombre: ");
                                String nuevoN = sc.nextLine();
                                System.out.print("Nueva descripción: ");
                                String nuevaD = sc.nextLine();
                                rDao.actualizar(new Recurso(idMod, nuevoN, nuevaD));
                            } catch (Exception e) {
                                System.out.println("Error al modificar.");
                            }
                            break;

                        case "4":
                            List<Recurso> lista = rDao.listar();
                            if (lista.isEmpty()) System.out.println("No hay recursos.");
                            else {
                                for (Recurso r : lista) {
                                    System.out.println(r.getId() + " - " + r.getNombre() + " (" + r.getDescripcion() + ")");
                                }
                            }
                            break;

                        case "5":
                            System.out.print("Nombre a buscar: ");
                            String busqueda = sc.nextLine();
                            List<Recurso> resultados = rDao.buscarPorNombre(busqueda);
                            if (resultados.isEmpty()) System.out.println("No se encontraron coincidencias.");
                            else {
                                for (Recurso r : resultados)
                                    System.out.println("ID: " + r.getId() + " | " + r.getNombre());
                            }
                            break;

                        case "0":
                            volver = true;
                            break;

                        default:
                            System.out.println("Opción no válida.");
                    }
                }
            } else {
                System.out.println("Comando no reconocido. Prueba con 'usuarios' o 'recursos'.");
            }
        }
    }
}