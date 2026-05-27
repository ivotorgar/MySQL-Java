package controller;

import View.ReservaView;
import dao.ReservaDAO;
import model.Reserva;
import java.time.LocalDate;
import java.util.List;

/**
 * Controlador de Reservas.
 */

public class ReservaController {
    // Inyección de dependencias: El controlador instancia la Vista y el DAO
    // para delegarles las tareas específicas que a cada uno le corresponden.
    private ReservaView view = new ReservaView();
    private ReservaDAO reservaDAO = new ReservaDAO();

    /**
     * Gestiona el menú de reservas.
     */

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            // La vista muestra el menú y el controlador captura la decisión.
            opcion = view.mostrarMenuReservas();

            switch (opcion) {
                case 1: // Acción: Listar
                    List<Reserva> lista = reservaDAO.listarTodos();
                    view.mostrarListaReservas(lista);
                    break;

                case 2: { // Acción: Registro (Insertar)
                    String email = view.pedirEmailUsuario();
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();
                    LocalDate fecha = view.pedirFechaReserva();

                    Reserva nuevaReserva = new Reserva(email, idRecurso, idHorario, fecha);

                    reservaDAO.insertar(nuevaReserva);

                    view.mostrarMensaje("✅ Reserva procesada.");
                    break;
                }

                case 3: // Acción: Borrar
                    int idBorrar = view.pedirIdReserva();
                    int idRecursoValidar = view.pedirIdRecurso();

                    // Llamada al DAO para ejecutar la sentencia DELETE en MySQL.
                    reservaDAO.borrar(idBorrar, idRecursoValidar);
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