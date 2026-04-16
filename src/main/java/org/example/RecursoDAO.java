package org.example;

import model.Recurso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO {

    // Añadir un Recurso
    public void insertar(String nombre, String desc) {
        String sql = "INSERT INTO RECURSO (nombre_recurso, descripcion) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, desc);
            ps.executeUpdate();
            System.out.println("✅ Recurso añadido");
        } catch (Exception e) {
            System.out.println("Error al añadir recurso");
        }
    }

    // Ver todos los Recursos
    public List<Recurso> listar() {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM RECURSO";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Recurso(rs.getInt(1), rs.getString(2), rs.getString(3)));
            }
        } catch (Exception e) { }
        return lista;
    }

    // Borrar Recursos
    public void borrar(int id) {
        String sql = "DELETE FROM RECURSO WHERE id_recurso = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Recurso eliminado");
        } catch (Exception e) {
            System.out.println("No se pudo borrar");
        }
    }
}