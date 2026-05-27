package controller;

import View.UsuarioView;
import dao.UsuarioDAO;
import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;
import java.util.List;

public class UsuarioController {
    private UsuarioView view = new UsuarioView();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            opcion = view.mostrarMenuUsuarios();

            switch (opcion) {
                case 1: // Listar
                    List<Usuario> lista = usuarioDAO.listarTodos();
                    view.mostrarLista(lista);
                    break;

                case 2: // Insertar especializado
                    Usuario nuevoUsuario = view.pedirDatosNuevoUsuario();
                    if (nuevoUsuario instanceof Administrador) {
                        usuarioDAO.insertarAdministrador((Administrador) nuevoUsuario);
                    } else if (nuevoUsuario instanceof UsuarioNormal) {
                        usuarioDAO.insertarUsuarioNormal((UsuarioNormal) nuevoUsuario);
                    }
                    break;

                case 3: // Eliminar
                    String correo = view.pedirCorreo();
                    if (view.confirmarAccion("¿Está seguro de que desea eliminar este usuario y todo su perfil?")) {
                        usuarioDAO.borrar(correo);
                    } else {
                        view.mostrarMensaje("Operación cancelada.");
                    }
                    break;

                case 4: // Login
                    String emailLogin = view.pedirCorreo();
                    String passLogin = view.pedirPassword();
                    Usuario u = usuarioDAO.login(emailLogin, passLogin);

                    if (u != null) {
                        view.mostrarMensaje("¡Bienvenido, " + u.getNombre() + "! Tipo: " + u.getTipoUsuario());
                    } else {
                        view.mostrarMensaje("❌ Credenciales incorrectas.");
                    }
                    break;

                case 0:
                    view.mostrarMensaje("⬅️ Volviendo al Menú Principal...");
                    break;

                case -1:
                    // Error de formato ya gestionado por la vista
                    break;

                default:
                    view.mostrarMensaje("❌ Opción no válida. Inténtalo de nuevo.");
                    break;
            }
        }
    }
}