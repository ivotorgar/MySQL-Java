package controller;

import View.RecursoView;
import dao.RecursoDAO;
import model.Recurso;
import java.util.List;

/**
 * Controlador de Recursos.
 */

public class RecursoController {
    // Inyección de dependencias: El controlador necesita la Vista y el DAO para operar.
    private RecursoView view = new RecursoView();
    private RecursoDAO recursoDAO = new RecursoDAO();

    /**
      Gestiona el menú de recursos.
     */

    public void iniciar() {
        int opcion = -1;

        // Mantiene la aplicación abierta en este módulo hasta que el usuario decida salir.
        while (opcion != 0) {
            opcion = view.mostrarMenuRecursos();

            switch (opcion) {
                case 1: // Acción: Listar
                    List<Recurso> lista = recursoDAO.listar();
                    view.mostrarListaRecursos(lista);
                    break;

                case 2: // Acción: Insertar
                    Recurso nuevo = view.pedirDatosNuevoRecurso();
                    recursoDAO.insertar(nuevo.getNombre(), nuevo.getDescripcion());
                    view.mostrarMensaje("✅ Recurso registrado con éxito.");
                    break;

                case 3:
                    int idBorrar = view.pedirIdRecurso();
                    recursoDAO.borrar(idBorrar);
                    break;
                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                case -1:
                    break;

                default:
                    view.mostrarMensaje("❌ Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}