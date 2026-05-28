package controller;

import View.UsuarioView;
import dao.UsuarioDAO;
import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;
import java.util.List;

/**
 * Controlador de Usuarios.
 */

public class UsuarioController {
    private UsuarioView view = new UsuarioView();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuUsuarios();

            switch (opcion) {
                case 1: // Acción: Listar
                    // Obtenemos la lista de usuarios
                    List<Usuario> lista = usuarioDAO.listarTodos();
                    view.mostrarLista(lista);
                    break;

                case 2: // Acción: Insertar
                    // La vista nos devuelve un objeto Usuario, pero puede ser Administrador o UsuarioNormal
                    Usuario nuevoUsuario = view.pedirDatosNuevoUsuario();

                    // Aplicamos 'instanceof' para determinar el tipo real y delegar al método DAO correspondiente
                    if (nuevoUsuario instanceof Administrador) {
                        usuarioDAO.insertarAdministrador((Administrador) nuevoUsuario);
                    } else if (nuevoUsuario instanceof UsuarioNormal) {
                        usuarioDAO.insertarUsuarioNormal((UsuarioNormal) nuevoUsuario);
                    }
                    break;

                case 3: // Acción: Eliminar
                    String correo = view.pedirCorreo();
                    if (view.confirmarAccion("¿Está seguro de que desea eliminar este usuario y todo su perfil?")) {
                        usuarioDAO.borrar(correo);
                    } else {
                        view.mostrarMensaje("Operación cancelada.");
                    }
                    break;

                case 4: // Acción: Login (Autenticación)
                    String emailLogin = view.pedirCorreo();
                    String passLogin = view.pedirPassword();
                    Usuario u = usuarioDAO.login(emailLogin, passLogin);

                    if (u != null) {
                        view.mostrarMensaje("¡Bienvenido, " + u.getNombre() + "! Tipo: " + u.getTipoUsuario());
                    } else {
                        view.mostrarMensaje("Credenciales incorrectas.");
                    }
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                default:
                    if (opcion != -1) view.mostrarMensaje("Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}