package dao;

import model.Recurso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO de Recursos.
 * Es la clase responsable de ejecutar consultas SQL contra la tabla 'recurso'.
 */

public class RecursoDAO {

    // Método INSERT: Guarda un nuevo recurso.
    public void insertar(String nombre, String descripcion) {
        String sql = "INSERT INTO recurso (nombre, descripcion) VALUES (?, ?)";
        // Try-with-resources asegura que la conexión y el statement se cierren solos.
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

    // Método LISTAR: Recupera todos los recursos como una lista de objetos Java.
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

    // Método BORRAR: Elimina un recurso por su ID.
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

    // Método ACTUALIZAR: Modifica un recurso existente.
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

    // Método BUSCAR: Consulta flexible usando LIKE.
    public List<Recurso> buscarPorNombre(String nombre) {
        List<Recurso> lista = new ArrayList<>();
        String sql = "SELECT * FROM recurso WHERE nombre LIKE ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + nombre + "%"); // Los '%' permiten coincidencias parciales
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