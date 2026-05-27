package controller;

import View.HorarioView;
import dao.HorarioDAO;
import model.horario;
import java.util.List;

public class HorarioController {
    private HorarioView view = new HorarioView();
    private HorarioDAO horarioDAO = new HorarioDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuHorarios();

            switch (opcion) {
                case 1: // Listar
                    List<horario> lista = horarioDAO.listarTodos(); // Asegúrate de que se llama así en tu DAO
                    view.mostrarListaHorarios(lista);
                    break;

                case 2: // Insertar
                    System.out.println("\n--- ALTA DE HORARIO ---");
                    view.mostrarMensaje("⚡ (Nota: Puedes implementar la lectura de datos de turnos/horas aquí si tu HorarioDAO lo requiere)");
                    break;

                case 3: // Borrar
                    int idBorrar = view.pedirIdHorario();
                    horarioDAO.borrar(idBorrar); // Ajusta al nombre de tu método de borrado
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                default:
                    if (opcion != -1) view.mostrarMensaje("❌ Opción no válida.");
                    break;
            }
        }
    }
}