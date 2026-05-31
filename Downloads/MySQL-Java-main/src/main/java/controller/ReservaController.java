package controller;

import View.ReservaView;
import dao.DisponibleEnDAO;
import dao.HorarioDAO;
import dao.ReservaDAO;
import dao.UsuarioDAO;
import model.Reserva;
import model.horario;

import java.time.LocalDate;
import java.util.List;

public class ReservaController {
    private ReservaView view = new ReservaView();
    private ReservaDAO reservaDAO = new ReservaDAO();
    private HorarioDAO horarioDAO = new HorarioDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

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

                    List<horario> todosLosHorarios = horarioDAO.listarTodos();
                    int idHorarioSeleccionado = view.pedirFranjaHoraria(todosLosHorarios);

                    if (idHorarioSeleccionado != -1) {
                        DisponibleEnDAO dispDAO = new DisponibleEnDAO();
                        dispDAO.vincularSiNoExiste(idRecurso, idHorarioSeleccionado);

                        int idUsuario = usuarioDAO.obtenerIdPorEmail(email);
                        if (idUsuario != -1) {
                            horario h = horarioDAO.buscarPorId(idHorarioSeleccionado);
                            LocalDate fecha = view.pedirFechaReserva();

                            String motivo = view.pedirMotivoReserva();
                            if (motivo == null || motivo.trim().isEmpty()) {
                                motivo = "Reserva sin motivo";
                            }

                            Reserva nuevaReserva = new Reserva(idRecurso, 0, idUsuario, fecha,
                                    h.getHoraInicio(), h.getHoraFin(), null, 1, motivo, "Sin observaciones");

                            if (reservaDAO.insertar(nuevaReserva)) {
                                view.mostrarMensaje("Reserva realizada con éxito.");
                            }
                        }
                    }
                    break;
                }
                case 3:
                    int idReserva = view.pedirIdReserva();
                    
                    boolean borrado = reservaDAO.anular(idReserva);

                    if (borrado) {
                        view.mostrarMensaje("Reserva eliminada correctamente.");
                    } else {
                        view.mostrarMensaje("Error: No se pudo eliminar la reserva.");
                    }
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
