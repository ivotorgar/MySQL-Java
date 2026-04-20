package org.example.controller;

import org.example.dao.RecursoDAO;
import org.example.dao.UsuarioDAO;
import org.example.model.Recurso;
import org.example.model.Usuario;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UsuarioDAO uDao = new UsuarioDAO();
        RecursoDAO rDao = new RecursoDAO();

        System.out.println("=== SISTEMA DE RESERVAS (Comandos básicos) ===");
        System.out.println("USUARIOS: añadir, iniciar, ver usuarios, eliminar cuenta");
        System.out.println("RECURSOS: añadir recurso, ver recursos, borrar recurso");
        System.out.println("OTROS: salir");

        while (true) {
            System.out.print("\n> ");
            String cmd = sc.nextLine().toLowerCase().trim();

            if (cmd.equals("salir")) break;

            // --- SECCIÓN USUARIOS ---

                    // Añadir org.example.model.Usuario
            if (cmd.equals("añadir")) {
                try {
                    System.out.print("Nombre: ");
                    String nom = sc.nextLine();
                    System.out.print("Correo: ");
                    String cor = sc.nextLine();
                    System.out.print("Pass: ");
                    String ps = sc.nextLine();
                    System.out.print("Fecha (AAAA-MM-DD): ");
                    LocalDate fec = LocalDate.parse(sc.nextLine());
                    uDao.insertarUsuario(new Usuario(cor, ps, nom, fec, "Normal"));
                } catch (Exception e) {
                    System.out.println("Error en los datos o fecha.");
                }

                // Iniciar Sesion con org.example.model.Usuario
            } else if (cmd.equals("iniciar")) {
                System.out.print("Correo: ");
                String cor = sc.nextLine();
                System.out.print("Pass: ");
                String ps = sc.nextLine();
                Usuario u = uDao.login(cor, ps);
                if (u != null) System.out.println("✅ Bienvenido " + u.getNombre());
                else System.out.println("Datos incorrectos.");

                // Ver usuarios
            } else if (cmd.equals("ver usuarios")) {
                for (Usuario u : uDao.listarTodos()) {
                    System.out.println("- " + u.getNombre() + " (" + u.getCorreo() + ")");
                }

                // Eliminar org.example.model.Usuario
            } else if (cmd.equals("eliminar cuenta")) {
                System.out.print("Correo a borrar: ");
                uDao.borrar(sc.nextLine());
            }

            // --- SECCIÓN RECURSOS ---

                // Añadir Recursos
            else if (cmd.equals("añadir recurso")) {
                System.out.print("Nombre recurso: ");
                String n = sc.nextLine();
                System.out.print("Descripción: ");
                String d = sc.nextLine();
                rDao.insertar(n, d);

                // Ver Recursos
            } else if (cmd.equals("ver recursos")) {
                for (Recurso r : rDao.listar()) {
                    System.out.println("ID: " + r.getId() + " | " + r.getNombre() + " (" + r.getDescripcion() + ")");
                }

                // Borrar Recursos
            } else if (cmd.equals("borrar recurso")) {
                try {
                    System.out.print("ID a borrar: ");
                    int id = Integer.parseInt(sc.nextLine());
                    rDao.borrar(id);
                } catch (Exception e) {
                    System.out.println("Escribe un número de ID válido.");
                }
            } else {
                System.out.println("Comando no reconocido.");
            }
        }
    }
}
