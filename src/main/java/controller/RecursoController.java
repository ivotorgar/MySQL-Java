package controller;

import View.RecursoView;
import dao.RecursoDAO;
import model.Recurso;
import java.util.List;

public class RecursoController {
    private RecursoView view = new RecursoView();
    private RecursoDAO recursoDAO = new RecursoDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuRecursos();

            switch (opcion) {
                case 1: // Listar
                    List<Recurso> lista = recursoDAO.listar();                    view.mostrarListaRecursos(lista);
                    break;

                case 2: // Insertar
                    Recurso nuevo = view.pedirDatosNuevoRecurso();
                    recursoDAO.insertar(nuevo.getNombre(), nuevo.getDescripcion());
                    break;

                case 3: // Borrar
                    int idBorrar = view.pedirIdRecurso();
                    recursoDAO.borrar(idBorrar);
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                case -1:
                    // Error de formato capturado en la vista
                    break;

                default:
                    view.mostrarMensaje("❌ Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}