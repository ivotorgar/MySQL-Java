package test;

import dao.UsuarioDAO;
import model.Administrador;
import model.Usuario;
import model.UsuarioNormal;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de Pruebas para UsuarioDAO.
 * Valida la creación, login y eliminación de los distintos tipos de usuarios
 */

class UsuarioDAOTest {
    private static UsuarioDAO dao;

    @BeforeAll
    static void setup() {
        dao = new UsuarioDAO();
    }

    /**
     * Prueba de integración para UsuarioNormal:
     */

    @Test
    void testInsertarYBorrarUsuarioNormal() {
        LocalDate fecha = LocalDate.of(2026, 4, 20);
        UsuarioNormal u = new UsuarioNormal(
                "test_normal@gmail.com",
                "1234",
                "User Normal",
                fecha,
                "Calle Falsa 123",
                "600111222",
                "foto_perfil.jpg"
        );

        dao.insertarUsuarioNormal(u);

        // Verificamos el login (Autenticación)
        Usuario recuperado = dao.login("test_normal@gmail.com", "1234");
        assertNotNull(recuperado, "El usuario normal debería estar guardado.");
        assertEquals("User Normal", recuperado.getNombre());

        // Limpieza: Eliminamos el registro
        dao.borrar("test_normal@gmail.com");
        assertNull(dao.login("test_normal@gmail.com", "1234"), "El usuario debería haber sido eliminado.");
    }

    /**
     * Prueba de integración para Administrador:
     * Verifica la lógica de inserción especializada para administradores.
     */

    @Test
    void testInsertarYBorrarAdministrador() {
        LocalDate fecha = LocalDate.of(2026, 4, 20);
        Administrador admin = new Administrador(
                "admin@gmail.com",
                "admin123",
                "Admin System",
                fecha,
                "912344556"
        );

        dao.insertarAdministrador(admin);

        Usuario recuperado = dao.login("admin@gmail.com", "admin123");
        assertNotNull(recuperado, "El administrador debería estar guardado.");

        dao.borrar("admin@gmail.com");
        assertNull(dao.login("admin@gmail.com", "admin123"), "El admin debería haber sido eliminado.");
    }

    @Test
    void testListar() {
        List<Usuario> lista = dao.listarTodos();
        assertNotNull(lista, "La lista de usuarios no debería ser nula.");
    }
}