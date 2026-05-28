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
    public boolean insertar(Reserva res) {
        String sql = "INSERT INTO reserva (id_recurso, id_reserva_local, id_usuario, fecha, hora_inicio, hora_fin) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, res.getIdRecurso());
            ps.setInt(2, res.getIdReservaLocal()); // Asegúrate de asignar un ID único local
            ps.setInt(3, res.getIdUsuario());
            ps.setDate(4, java.sql.Date.valueOf(res.getFecha()));
            ps.setTime(5, res.getHoraInicio());
            ps.setTime(6, res.getHoraFin());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar en base de datos: " + e.getMessage());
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