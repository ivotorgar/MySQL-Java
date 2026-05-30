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

                    // 1. En lugar de buscar solo los asignados, mostramos TODOS los horarios existentes
                    List<horario> todosLosHorarios = horarioDAO.listarTodos();

                    // 2. Pedimos que elija cualquiera de los horarios del sistema
                    int idHorarioSeleccionado = view.pedirFranjaHoraria(todosLosHorarios);

                    if (idHorarioSeleccionado != -1) {
                        // 3. AUTOMATIZACIÓN: Vinculamos el recurso y el horario en la tabla DISPONIBLEEN
                        DisponibleEnDAO dispDAO = new DisponibleEnDAO();
                        dispDAO.vincularSiNoExiste(idRecurso, idHorarioSeleccionado);

                        int idUsuario = usuarioDAO.obtenerIdPorEmail(email);
                        if (idUsuario != -1) {
                            horario h = horarioDAO.buscarPorId(idHorarioSeleccionado);
                            LocalDate fecha = view.pedirFechaReserva();

                            Reserva nuevaReserva = new Reserva(idRecurso, 0, idUsuario, fecha,
                                    h.getHoraInicio(), h.getHoraFin(), null, 1, "Reserva", "Sin observaciones");

                            if (reservaDAO.insertar(nuevaReserva)) {
                                view.mostrarMensaje("✅ Reserva realizada y recurso vinculado automáticamente.");
                            }
                        }
                    }
                    break;
                }
                case 3: {
                    int idBorrar = view.pedirIdReserva();
                    int idRecursoValidar = view.pedirIdRecurso(); // Pide el segundo dato necesario
                    reservaDAO.borrar(idRecursoValidar, idBorrar); // Pasa los dos argumentos
                    break;
                }

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;
                default:
                    view.mostrarMensaje("❌ Opción no válida.");
                    break;
            }
        }
    }
}