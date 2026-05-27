package controller;

import View.HorarioView;
import dao.HorarioDAO;
import model.horario;
import java.util.List;

/**
 * Controlador de Horarios.
 */

public class HorarioController {
    private HorarioView view = new HorarioView();
    private HorarioDAO horarioDAO = new HorarioDAO();

    /**
     * Inicia el bucle de control para la gestión de horarios.
     */

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuHorarios();

            switch (opcion) {
                case 1: // Acción: Listar
                    // Recupera la lista completa de la BD y la envía a la vista.
                    List<horario> lista = horarioDAO.listarTodos();
                    view.mostrarListaHorarios(lista);
                    break;

                case 2: // Acción: Insertar
                    // Nota: Aquí se integrarían los métodos de la vista para pedir horaInicio,
                    System.out.println("\n--- ALTA DE HORARIO ---");
                    view.mostrarMensaje("Nota: Implementa la lectura de datos aquí usando view.pedirDatosHorario()");
                    break;

                case 3: // Acción: Borrar
                    // Recoge el ID de la vista y delega la ejecución del DELETE al DAO.
                    int idBorrar = view.pedirIdHorario();
                    horarioDAO.borrar(idBorrar);
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                default:
                    if (opcion != -1) view.mostrarMensaje("Opción no válida.");
                    break;
            }
        }
    }
}