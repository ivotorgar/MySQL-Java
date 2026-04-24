package dao;

import model.Recurso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO {
    public void insertar(String nombre, String descripcion) {
        String sql = "INSERT INTO recurso (nombre, descripcion) VALUES (?, ?)";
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
        String sql = "SELECT id_recurso, nombre, descripcion FROM recurso";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Recurso(
                        rs.getInt("id_recurso"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar recursos: " + e.getMessage());
        }
        return lista;
    }

    public void borrar(int id) {
        String sql = "DELETE FROM recurso WHERE id_recurso = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Recurso eliminado");
        } catch (SQLException e) {
            System.out.println("Error al borrar recurso: " + e.getMessage());
        }
    }

    public void actualizar(Recurso r) {
        String sql = "UPDATE recurso SET nombre = ?, descripcion = ? WHERE id_recurso = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, r.getNombre());
            ps.setString(2, r.getDescripcion());
            ps.setInt(3, r.getId());
            ps.executeUpdate();
            System.out.println("✅ Recurso modificado correctamente");
        } catch (SQLException e) {
            System.out.println("Error al modificar recurso: " + e.getMessage());
        }
    }

    public List<Recurso> buscarPorNombre(String nombre) {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM recurso WHERE nombre LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Recurso(
                            rs.getInt("id_recurso"),
                            rs.getString("nombre"),
                            rs.getString("descripcion")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar recurso: " + e.getMessage());
        }
        return lista;
    }

}