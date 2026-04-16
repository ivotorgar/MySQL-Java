package org.example;

import model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void insertarUsuario(Usuario u) {
        // Asegúrate de que el nombre de la columna 'tipo' sea igual en tu DB (vimos 'tipo_usuario' en tu captura)
        String sql = "INSERT INTO USUARIO (correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getCorreo());
            ps.setString(2, u.getPass());
            ps.setString(3, u.getNombre());
            ps.setDate(4, Date.valueOf(u.getFechaNacimiento()));
            ps.setString(5, u.getTipo());
            ps.executeUpdate();
            System.out.println("Usuario guardado");
        } catch (SQLException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public Usuario login(String correo, String pass) {
        // Usamos SELECT * para que traiga todo en el orden de la tabla
        String sql = "SELECT * FROM USUARIO WHERE correo_electronico = ? AND contrasena = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // El ID es el 1, así que empezamos en el 2
                return new Usuario(
                        rs.getString(2), // correo_electronico
                        rs.getString(3), // contrasena
                        rs.getString(4), // nombre
                        rs.getDate(5).toLocalDate(), // fecha_nacimiento
                        rs.getString(6)  // tipo_usuario
                );
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }

    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM USUARIO";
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
        } catch (SQLException e) { }
        return lista;
    }

    public void borrar(String correo) {
        String sql = "DELETE FROM USUARIO WHERE correo_electronico = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            ps.executeUpdate();
            System.out.println("🗑️ Usuario eliminado");
        } catch (SQLException e) { }
    }
}