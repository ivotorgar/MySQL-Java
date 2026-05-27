package controller;

import View.ReservaView;
import dao.ReservaDAO;
import model.Reserva;
import java.time.LocalDate;
import java.util.List;

public class ReservaController {
    private ReservaView view = new ReservaView();
    private ReservaDAO reservaDAO = new ReservaDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuReservas();

            switch (opcion) {
                case 1: // Listar todas las reservas
                    List<Reserva> lista = reservaDAO.listarTodos(); // Cambia al nombre de tu método si es 'listar'
                    view.mostrarListaReservas(lista);
                    break;

                case 2: { // Bloque de registro de reserva
                    String email = view.pedirEmailUsuario();
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();
                    LocalDate fecha = view.pedirFechaReserva();

                    Reserva nuevaReserva = new Reserva(email, idRecurso, idHorario, fecha);

                    reservaDAO.insertar(nuevaReserva);

                    view.mostrarMensaje("✅ Reserva procesada.");
                    break;
                }

                case 3: // Borrar / Anular reserva
                    int idBorrar = view.pedirIdReserva();
                    int idRecursoValidar = view.pedirIdRecurso(); // Pide el ID del recurso

                    reservaDAO.borrar(idBorrar, idRecursoValidar); // 🔥 Pasamos los 2 argumentos que espera
                    view.mostrarMensaje("✅ Operación de borrado procesada.");
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                default:
                    if (opcion != -1) view.mostrarMensaje("❌ Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}