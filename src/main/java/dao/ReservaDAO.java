package dao;

import model.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Reservas.
 * Encargado de la entidad Reserva.
 */

public class ReservaDAO {

    /**
     * Inserta una nueva reserva.
     */

    public void insertar(Reserva r) {
        String sql = "INSERT INTO reserva (id_recurso, id_reserva_local, id_usuario, fecha, hora_inicio, hora_fin, coste, numero_plazas, motivo, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Mapeo de atributos Java a tipos SQL.
            ps.setInt(1, r.getIdRecurso());
            ps.setInt(2, r.getIdReservaLocal());
            ps.setInt(3, r.getIdUsuario());
            ps.setDate(4, Date.valueOf(r.getFecha())); // Conversión de LocalDate a SQL Date
            ps.setTime(5, r.getHoraInicio());
            ps.setTime(6, r.getHoraFin());
            ps.setBigDecimal(7, r.getCoste());
            ps.setInt(8, r.getNumeroPlazas());
            ps.setString(9, r.getMotivo());
            ps.setString(10, r.getObservaciones());
            ps.executeUpdate();
            System.out.println("✅ Reserva insertada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al insertar reserva: " + e.getMessage());
        }
    }

    /**
     * Borra una reserva usando su clave compuesta (id_recurso y id_reserva_local).
     */

    public void borrar(int idRecurso, int idReservaLocal) {
        String sql = "DELETE FROM reserva WHERE id_recurso = ? AND id_reserva_local = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRecurso);
            ps.setInt(2, idReservaLocal);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("🗑️ Reserva eliminada correctamente.");
            } else {
                System.out.println("⚠️ No se encontró la reserva.");
            }
        } catch (SQLException e) {
            System.out.println("Error al borrar reserva: " + e.getMessage());
        }
    }

    /**
     * Actualiza los datos de una reserva existente.
     * Es fundamental incluir todos los campos modificables en la consulta UPDATE.
     */

    public void actualizar(Reserva r) {
        String sql = "UPDATE reserva SET id_usuario = ?, fecha = ?, hora_inicio = ?, hora_fin = ?, coste = ?, numero_plazas = ?, motivo = ?, observaciones = ? WHERE id_recurso = ? AND id_reserva_local = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, r.getIdUsuario());
            ps.setDate(2, Date.valueOf(r.getFecha()));
            ps.setTime(3, r.getHoraInicio());
            ps.setTime(4, r.getHoraFin());
            ps.setBigDecimal(5, r.getCoste());
            ps.setInt(6, r.getNumeroPlazas());
            ps.setString(7, r.getMotivo());
            ps.setString(8, r.getObservaciones());
            ps.setInt(9, r.getIdRecurso());
            ps.setInt(10, r.getIdReservaLocal());
            ps.executeUpdate();
            System.out.println("✅ Reserva actualizada correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al actualizar reserva: " + e.getMessage());
        }
    }

    /**
     * Recupera todas las reservas de la base de datos y las transforma en una lista de objetos.
     */

    public List<Reserva> listarTodos() {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reserva";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                // Instanciación del objeto con los valores obtenidos del ResultSet.
                lista.add(new Reserva(
                        rs.getInt("id_recurso"),
                        rs.getInt("id_reserva_local"),
                        rs.getInt("id_usuario"),
                        rs.getDate("fecha").toLocalDate(), // Conversión inversa: SQL Date a LocalDate
                        rs.getTime("hora_inicio"),
                        rs.getTime("hora_fin"),
                        rs.getBigDecimal("coste"),
                        rs.getInt("numero_plazas"),
                        rs.getString("motivo"),
                        rs.getString("observaciones")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar reservas: " + e.getMessage());
        }
        return lista;
    }
}