package dao;

import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // --- INSERTAR ADMINISTRADOR (Doble tabla: usuario + administrador) ---
    public void insertarAdministrador(Administrador a) {
        String sqlUser = "INSERT INTO usuario (correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) VALUES (?, ?, ?, ?, 'Administrador')";
        String sqlAdmin = "INSERT INTO administrador (correo_usuario, telefono_guardia) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false); // Iniciamos transacción

            try (PreparedStatement ps1 = con.prepareStatement(sqlUser);
                 PreparedStatement ps2 = con.prepareStatement(sqlAdmin)) {

                // Tabla base
                ps1.setString(1, a.getCorreo());
                ps1.setString(2, a.getPass());
                ps1.setString(3, a.getNombre());
                ps1.setDate(4, Date.valueOf(a.getFechaNacimiento()));
                ps1.executeUpdate();

                // Tabla específica
                ps2.setString(1, a.getCorreo());
                ps2.setString(2, a.getTelefonoGuardia());
                ps2.executeUpdate();

                con.commit(); // Guardamos todo
                System.out.println("✅ Administrador guardado correctamente");
            } catch (SQLException e) {
                con.rollback(); // Si falla algo, volvemos atrás
                System.out.println("❌ Error al guardar administrador: " + e.getMessage());
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    // --- INSERTAR USUARIO NORMAL (Doble tabla: usuario + perfil_usuario) ---
    public void insertarUsuarioNormal(UsuarioNormal u) {
        String sqlUser = "INSERT INTO usuario (correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) VALUES (?, ?, ?, ?, 'Normal')";
        String sqlPerfil = "INSERT INTO perfil_usuario (correo_usuario, direccion, telefono_movil, fotografia) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);

            try (PreparedStatement ps1 = con.prepareStatement(sqlUser);
                 PreparedStatement ps2 = con.prepareStatement(sqlPerfil)) {

                ps1.setString(1, u.getCorreo());
                ps1.setString(2, u.getPass());
                ps1.setString(3, u.getNombre());
                ps1.setDate(4, Date.valueOf(u.getFechaNacimiento()));
                ps1.executeUpdate();

                ps2.setString(1, u.getCorreo());
                ps2.setString(2, u.getDireccion());
                ps2.setString(3, u.getTelefonoMovil());
                ps2.setString(4, u.getFotografia());
                ps2.executeUpdate();

                con.commit();
                System.out.println("✅ Usuario Normal y Perfil guardados correctamente");
            } catch (SQLException e) {
                con.rollback();
                System.out.println("❌ Error al guardar usuario normal: " + e.getMessage());
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Usuario login(String correo, String pass) {
        // Usamos el nombre exacto de la columna: correo_electronico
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
                        rs.getString("tipo_usuario") // Columna ENUM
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

    public void borrar(String correo) {
        // Gracias al ON DELETE CASCADE en MariaDB, al borrar aquí,
        // se borra automáticamente de 'perfil_usuario' o 'administrador'.
        String sql = "DELETE FROM usuario WHERE correo_electronico = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.executeUpdate();
            System.out.println("🗑️ Usuario y sus datos asociados eliminados");
        } catch (SQLException e) {
            System.out.println("Error al borrar usuario: " + e.getMessage());
        }
    }
}