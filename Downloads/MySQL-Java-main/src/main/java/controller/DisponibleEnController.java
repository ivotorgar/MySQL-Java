package controller;

import View.DisponibleEnView;
import dao.DisponibleEnDAO;
import model.DisponibleEn;
import java.util.List;

/**
 * Controlador de Disponibilidad.
 */
public class DisponibleEnController {
    private DisponibleEnView view = new DisponibleEnView();
    private DisponibleEnDAO disponibleEnDAO = new DisponibleEnDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuDisponibilidad();

            switch (opcion) {
                case 1: {
                    List<DisponibleEn> lista = disponibleEnDAO.listarTodos();
                    view.mostrarListaDisponibilidad(lista);
                    break;
                }

                case 2: {
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();

                    DisponibleEn nuevaAsignacion = new DisponibleEn(idRecurso, idHorario);

                    disponibleEnDAO.insertar(nuevaAsignacion);
                    view.mostrarMensaje("✅ Asignación guardada manualmente.");
                    break;
                }

                case 3: {
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();
                    disponibleEnDAO.borrar(idRecurso, idHorario);
                    view.mostrarMensaje("✅ Registro eliminado correctamente.");
                    break;
                }

                case 0: {
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;
                }

                default: {
                    if (opcion != -1) view.mostrarMensaje("❌ Opción no válida.");
                    break;
                }
            }
        }
    }
}