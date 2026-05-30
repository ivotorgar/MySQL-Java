package controller;

import View.ReservaView;
import dao.HorarioDAO;
import dao.ReservaDAO;
import dao.UsuarioDAO; // Asegúrate de que esto esté importado
import model.Reserva;
import model.horario;

import java.time.LocalDate;
import java.util.List;

public class ReservaController {
    private ReservaView view = new ReservaView();
    private ReservaDAO reservaDAO = new ReservaDAO();
    private HorarioDAO horarioDAO = new HorarioDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO(); // 1. Instancia correctamente el DAO

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            opcion = view.mostrarMenuReservas();
            switch (opcion) {
                case 1:
                    List<Reserva> lista = reservaDAO.listarTodos();
                    view.mostrarListaReservas(lista);
                    break;

                case 2: {
                    String email = view.pedirEmailUsuario();
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();
                    LocalDate fecha = view.pedirFechaReserva();

                    int idUsuario = usuarioDAO.obtenerIdPorEmail(email);

                    if (idUsuario != -1) {
                        horario h = horarioDAO.buscarPorId(idHorario);
                        if (h != null) {
                            Reserva nuevaReserva = new Reserva(idRecurso, 0, idUsuario, fecha,
                                    h.getHoraInicio(), h.getHoraFin(),
                                    null, 1, "Reserva", "Sin observaciones");

                            if (reservaDAO.insertar(nuevaReserva)) {
                                view.mostrarMensaje("✅ Reserva procesada correctamente.");
                            } else {
                                view.mostrarMensaje("Error al registrar en la base de datos.");
                            }
                        } else {
                            view.mostrarMensaje("Error: El ID de horario " + idHorario + " no existe.");
                        }
                    } else {
                        view.mostrarMensaje("Error: No existe un usuario con ese correo.");
                    }
                    break;
                }

                case 3:
                    int idBorrar = view.pedirIdReserva();
                    int idRecursoValidar = view.pedirIdRecurso();
                    reservaDAO.borrar(idRecursoValidar, idBorrar);
                    break;

                case 0:
                    view.mostrarMensaje("Volviendo al Menú Principal...");
                    break;
                default:
                    view.mostrarMensaje("Opción no válida.");
                    break;
            }
        }
    }
}