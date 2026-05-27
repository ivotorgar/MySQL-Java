package dao;

import model.DisponibleEn;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de DisponibleEn.
 * Gestiona la tabla intermedia que vincula los Recursos con sus Horarios permitidos.
 * Permite definir qué recursos están disponibles en qué franjas horarias.
 */

public class DisponibleEnDAO {

    /**
     * Inserta una nueva relación.
     * solo requiere los IDs de las dos tablas que conecta.
     */

    public void insertar(DisponibleEn de) {
        String sql = "INSERT INTO DISPONIBLEEN (id_recurso, id_horario) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, de.getIdRecurso());
            ps.setInt(2, de.getIdHorario());
            ps.executeUpdate();
            System.out.println("✅ Vinculación de disponibilidad guardada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar en DISPONIBLEEN: " + e.getMessage());
        }
    }

    /**
     * Elimina una relación específica.
     * Utiliza una clave primaria para identificar la fila única.
     */

    public void borrar(int idRecurso, int idHorario) {
        String sql = "DELETE FROM DISPONIBLEEN WHERE id_recurso = ? AND id_horario = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRecurso);
            ps.setInt(2, idHorario);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("🗑️ Disponibilidad eliminada correctamente.");
            } else {
                System.out.println("No se encontró la vinculación especificada.");
            }
        } catch (SQLException e) {
            System.out.println("Error al borrar en DISPONIBLEEN: " + e.getMessage());
        }
    }

    /**
     * Lista todas las relaciones existentes.
     */

    public List<DisponibleEn> listarTodos() {
        List<DisponibleEn> lista = new ArrayList<>();
        String sql = "SELECT * FROM DISPONIBLEEN";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new DisponibleEn(
                        rs.getInt("id_recurso"),
                        rs.getInt("id_horario")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar DISPONIBLEEN: " + e.getMessage());
        }
        return lista;
    }
}