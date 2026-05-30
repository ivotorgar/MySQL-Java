package dao;

import model.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAO {

    /**
     * Inserta una nueva reserva usando los campos reales de tu tabla.
     * Nota: Debes asegurarte de obtener el ID del usuario y las horas antes de insertar.
     */
    public boolean insertar(Reserva r) {
        int nuevoId = obtenerSiguienteId();

        String sql = "INSERT INTO reserva (id_recurso, id_reserva_local, id_usuario, fecha, hora_inicio, hora_fin, numero_plazas, motivo, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.getIdRecurso());
            ps.setInt(2, nuevoId);
            ps.setInt(3, r.getIdUsuario());
            ps.setDate(4, Date.valueOf(r.getFecha()));
            ps.setTime(5, r.getHoraInicio());
            ps.setTime(6, r.getHoraFin());
            ps.setInt(7, r.getNumeroPlazas());
            ps.setString(8, r.getMotivo());
            ps.setString(9, r.getObservaciones());

            ps.executeUpdate();
            System.out.println("✅ Reserva guardada con éxito (Reserva #" + nuevoId + ").");
            return true;
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }


    public void borrar(int idRecurso, int idReservaLocal) {
        String sql = "DELETE FROM reserva WHERE id_recurso = ? AND id_reserva_local = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRecurso);
            ps.setInt(2, idReservaLocal);
            int filas = ps.executeUpdate();
            if (filas > 0) System.out.println("🗑️ Reserva eliminada.");
            else System.out.println("⚠️ No se encontró la reserva.");
        } catch (SQLException e) {
            System.out.println("Error al borrar: " + e.getMessage());
        }
    }

    // Añade este método en ReservaDAO.java
    public int obtenerSiguienteId() {
        String sql = "SELECT MAX(id_reserva_local) FROM reserva";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1) + 1;
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener ID: " + e.getMessage());
        }
        return 1; // Si no hay reservas, empieza por 1
    }

    public List<Reserva> listarTodos() {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reserva";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Reserva(
                        rs.getInt("id_recurso"),
                        rs.getInt("id_reserva_local"),
                        rs.getInt("id_usuario"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora_inicio"),
                        rs.getTime("hora_fin"),
                        rs.getBigDecimal("coste"),
                        rs.getInt("numero_plazas"),
                        rs.getString("motivo"),
                        rs.getString("observaciones")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
}