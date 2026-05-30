package dao;

import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Usuarios.
 */

public class UsuarioDAO {

    /**
     * Inserta un Administrador en dos tablas distintas.
     * Utiliza 'AutoCommit(false)' para asegurar que si falla el segundo insert,
     * se deshaga el primero (rollback).
     */

    public void insertarAdministrador(Administrador a) {
        String sqlUser = "INSERT INTO usuario (correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) VALUES (?, ?, ?, ?, 'Administrador')";
        String sqlAdmin = "INSERT INTO administrador (id_usuario, telefono_guardia) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Inicia la transacción

            try (PreparedStatement ps1 = con.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement ps2 = con.prepareStatement(sqlAdmin)) {

                // 1. Insertamos el usuario base
                ps1.setString(1, a.getCorreo());
                ps1.setString(2, a.getPass());
                ps1.setString(3, a.getNombre());
                ps1.setDate(4, Date.valueOf(a.getFechaNacimiento()));
                ps1.executeUpdate();

                // 2. Recuperamos el ID autogenerado por la base de datos
                try (ResultSet rs = ps1.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idUsuarioGenerado = rs.getInt(1);

                        // 3. Insertamos el perfil de administrador ligado al nuevo ID
                        ps2.setInt(1, idUsuarioGenerado);
                        ps2.setString(2, a.getTelefonoGuardia());
                        ps2.executeUpdate();
                    }
                }

                con.commit(); // Si todo sale bien, confirmamos los cambios
                System.out.println("✅ Administrador guardado correctamente");

            } catch (SQLException e) {
                con.rollback(); // Si algo falla, revertimos toda la operación
                System.out.println("❌ Error al guardar: " + e.getMessage());
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    /**
     * Inserta un usuario normal. Al igual que con el admin, gestiona la consistencia
     * entre la tabla usuario y la tabla perfil_usuario.
     */

    public void insertarUsuarioNormal(UsuarioNormal u) {
        String sqlUser = "INSERT INTO usuario (correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) VALUES (?, ?, ?, ?, 'Normal')";
        String sqlNormal = "INSERT INTO USUARIONORMAL (id_usuario, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            // Usamos RETURN_GENERATED_KEYS para capturar el ID
            try (PreparedStatement ps1 = con.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement ps2 = con.prepareStatement(sqlNormal)) {

                ps1.setString(1, u.getCorreo());
                ps1.setString(2, u.getPass());
                ps1.setString(3, u.getNombre());
                ps1.setDate(4, Date.valueOf(u.getFechaNacimiento()));
                ps1.executeUpdate();

                try (ResultSet rs = ps1.getGeneratedKeys()) {
                    if (rs.next()) {
                        int nuevoId = rs.getInt(1);

                        // Insertamos en USUARIONORMAL usando el ID generado
                        ps2.setInt(1, nuevoId);
                        ps2.setString(2, u.getCorreo());
                        ps2.executeUpdate();
                    }
                }

                con.commit();
                System.out.println("✅ Usuario Normal registrado correctamente en ambas tablas.");
            } catch (SQLException e) {
                con.rollback();
                System.out.println("❌ Error al guardar usuario normal: " + e.getMessage());
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // Método de Login

    public Usuario login(String correo, String pass) {
        String sql = "SELECT * FROM usuario WHERE correo_electronico = ? AND contrasena = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Usuario(
                        rs.getString("correo_electronico"),
                        rs.getString("contrasena"),
                        rs.getString("nombre"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getString("tipo_usuario")
                );
            }
        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
        }
        return null;
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Usuario(
                        rs.getString("correo_electronico"),
                        rs.getString("contrasena"),
                        rs.getString("nombre"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getString("tipo_usuario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error en listar usuarios: " + e.getMessage());
        }
        return lista;
    }

    public int obtenerIdPorEmail(String email) {
        // Es vital que busque en la tabla que la FK de la reserva exige
        String sql = "SELECT id_usuario FROM USUARIONORMAL WHERE email = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id_usuario");
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
        return -1;
    }

    /**
     * Borra un usuario eliminando primero sus registros dependientes
     * en tablas hijas para evitar errores de restricción de clave foránea.
     */

    public void borrar(String correo) {
        // SQL para borrar de las tablas hijas primero
        String sqlHijaNormal = "DELETE FROM USUARIONORMAL WHERE id_usuario = (SELECT id_usuario FROM usuario WHERE correo_electronico = ?)";
        String sqlHijaAdmin = "DELETE FROM administrador WHERE id_usuario = (SELECT id_usuario FROM usuario WHERE correo_electronico = ?)";
        // SQL para borrar el usuario padre
        String sqlPadre = "DELETE FROM usuario WHERE correo_electronico = ?";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Iniciamos transacción

            try (PreparedStatement ps1 = con.prepareStatement(sqlHijaNormal);
                 PreparedStatement ps2 = con.prepareStatement(sqlHijaAdmin);
                 PreparedStatement ps3 = con.prepareStatement(sqlPadre)) {

                // 1. Borramos de las posibles tablas hijas
                ps1.setString(1, correo);
                ps1.executeUpdate();

                ps2.setString(1, correo);
                ps2.executeUpdate();

                // 2. Borramos el usuario padre
                ps3.setString(1, correo);
                int filas = ps3.executeUpdate();

                if (filas > 0) {
                    con.commit();
                    System.out.println("Usuario y todos sus perfiles asociados eliminados correctamente.");
                } else {
                    System.out.println("No se encontró ningún usuario con ese correo.");
                }

            } catch (SQLException e) {
                con.rollback();
                System.out.println("Error al borrar el usuario: " + e.getMessage());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}