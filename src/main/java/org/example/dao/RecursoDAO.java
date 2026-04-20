package org.example.dao;

import org.example.model.Recurso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO {

    public void insertar(String nombre, String descripcion) {
        String sql = "INSERT INTO RECURSO (nombre_recurso, descripcion) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, descripcion);
            ps.executeUpdate();
            System.out.println("✅ Recurso guardado correctamente");
        } catch (SQLException e) {
            System.out.println("Error al añadir recurso: " + e.getMessage());
        }
    }

    public List<Recurso> listar() {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM RECURSO";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Recurso(
                        rs.getInt("id_recurso"),
                        rs.getString("nombre_recurso"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar recursos: " + e.getMessage());
        }
        return lista;
    }

    public void borrar(int id) {
        String sql = "DELETE FROM RECURSO WHERE id_recurso = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Recurso eliminado");
        } catch (SQLException e) {
            System.out.println("Error al borrar recurso: " + e.getMessage());
        }
    }
}