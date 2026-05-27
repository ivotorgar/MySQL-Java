package controller;

import View.DisponibleEnView;
import dao.DisponibleEnDAO;
import model.DisponibleEn;
import java.util.List;

/**
 * Controlador de Disponibilidad.
 */

public class DisponibleEnController {
    // Inyección de dependencias: El controlador necesita conocer su vista y su acceso a datos.
    private DisponibleEnView view = new DisponibleEnView();
    private DisponibleEnDAO disponibleEnDAO = new DisponibleEnDAO();

    public void iniciar() {
        int opcion = -1;

        // Bucle de control: Mantiene al usuario en este sub-menú hasta que seleccione '0'.
        while (opcion != 0) {
            opcion = view.mostrarMenuDisponibilidad();

            // Estructura de control: Define qué lógica ejecutar según la acción del usuario.
            // Usamos bloques { } para aislar variables y evitar conflictos de nombres (scope).
            switch (opcion) {
                case 1: { // Acción: Listar
                    // 1. Pedimos datos al DAO. 2. Enviamos esos datos a la Vista para mostrarlos.
                    List<DisponibleEn> lista = disponibleEnDAO.listarTodos();
                    view.mostrarListaDisponibilidad(lista);
                    break;
                }

                case 2: { // Acción: Insertar
                    // Recogemos los datos a través de la Vista.
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();

                    DisponibleEn nuevaAsignacion = new DisponibleEn(idRecurso, idHorario);

                    disponibleEnDAO.insertar(nuevaAsignacion);

                    view.mostrarMensaje("⏳ Asignación guardada.");
                    break;
                }

                case 3: { // Acción: Borrar
                    int idRecurso = view.pedirIdRecurso();
                    int idHorario = view.pedirIdHorario();
                    disponibleEnDAO.borrar(idRecurso, idHorario);
                    view.mostrarMensaje("✅ Registro eliminado correctamente.");
                    break;
                }

                case 0: { // Salida del módulo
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