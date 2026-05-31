package dao;

import model.horario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO de Horarios.
 * Proporciona los métodos necesarios para persistir y recuperar información de la tabla 'horario'.
 * Sigue el patrón DAO para trasladar la lógica a la base de datos.
 */

public class HorarioDAO {

    /**
     * Inserta un nuevo registro de horario.
     * Utiliza parámetros (?) para garantizar la seguridad de la consulta SQL.
     */

    public void insertar(Integer idRecurso, String diaSemana, java.sql.Time horaInicio, java.sql.Time horaFin) {
        String sql = "INSERT INTO horario (id_recurso, dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (idRecurso == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, idRecurso);
            }

            ps.setString(2, diaSemana);
            ps.setTime(3, horaInicio);
            ps.setTime(4, horaFin);

            ps.executeUpdate();
            System.out.println("✅ Horario registrado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al añadir horario: " + e.getMessage());
        }
    }

    /**
     * Elimina un horario mediante su clave primaria.
     */

    public void borrar(int idHorario) {
        String sql = "DELETE FROM horario WHERE id_horario = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idHorario);
            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("✅ Horario eliminado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró ningún horario con el ID: " + idHorario);
            }
        } catch (SQLException e) {
            System.out.println("Error al borrar: " + e.getMessage());
        }
    }

    /**
     * Actualiza los datos de un horario existente.
     */

    public void actualizar(horario h) {
        String sql = "UPDATE horario SET dia_semana = ?, hora_inicio = ?, hora_fin = ? WHERE id_horario = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, h.getDiaSemana());
            ps.setTime(2, h.getHoraInicio());
            ps.setTime(3, h.getHoraFin());
            ps.setInt(4, h.getId());
            ps.executeUpdate();
            System.out.println("✅ Horario modificado correctamente.");
        } catch (SQLException e) {
            System.out.println("Error al modificar horario: " + e.getMessage());
        }
    }

    /**
     * Recupera todos los horarios registrados en el sistema.
     */

    public List<horario> listarTodos() {
        List<horario> lista = new ArrayList<>();
        String sql = "SELECT * FROM horario";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                int idRecursoDB = rs.getInt("id_recurso");
                Integer idRecurso = rs.wasNull() ? null : idRecursoDB;

                lista.add(new horario(
                        rs.getInt("id_horario"),
                        idRecurso,
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio"),
                        rs.getTime("hora_fin")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar horarios: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Filtra los horarios asociados a un recurso específico.
     */

    public List<horario> buscarPorRecurso(int idRecurso) {
        List<horario> lista = new ArrayList<>();
        String sql = "SELECT * FROM horario WHERE id_recurso = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idRecurso);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new horario(
                            rs.getInt("id_horario"),
                            rs.getInt("id_recurso"),
                            rs.getString("dia_semana"),
                            rs.getTime("hora_inicio"),
                            rs.getTime("hora_fin")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println(" Error al buscar horarios del recurso: " + e.getMessage());
        }
        return lista;
    }

    public horario buscarPorId(int id) {
        String sql = "SELECT * FROM horario WHERE id_horario = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new horario(
                        rs.getInt("id_horario"),
                        rs.getInt("id_recurso"),
                        rs.getString("dia_semana"),
                        rs.getTime("hora_inicio"),
                        rs.getTime("hora_fin")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
}