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
                    List<horario> lista = horarioDAO.listarTodos();
                    view.mostrarListaHorarios(lista);
                    break;

                case 2: // Insertar
                    String[] datos = view.pedirDatosHorario();
                    try {
                        // datos[0] es el día, datos[1] es hora inicio, datos[2] es hora fin
                        String dia = datos[0].trim();
                        java.sql.Time hInicio = java.sql.Time.valueOf(datos[1].trim());
                        java.sql.Time hFin = java.sql.Time.valueOf(datos[2].trim());

                        // Pasamos null como primer argumento (el ID del recurso)
                        horarioDAO.insertar(null, dia, hInicio, hFin);
                        view.mostrarMensaje("✅ Horario registrado con éxito.");
                    } catch (IllegalArgumentException e) {
                        view.mostrarMensaje("Error: Formato de hora inválido (HH:MM:SS).");
                    }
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