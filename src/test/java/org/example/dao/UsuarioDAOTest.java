package org.example.dao;

import org.example.model.Usuario;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioDAOTest {
    private static UsuarioDAO dao;

    @BeforeAll
    static void setup() {
        dao = new UsuarioDAO();
    }

    @Test
    void testInsertarYBorrar() {

        // Datos de prueba
        LocalDate fecha = LocalDate.of(2026, 4, 20);
        Usuario u = new Usuario("test@junit.com", "1234", "JUnit Test", fecha, "Normal");
        dao.insertarUsuario(u);

        // 2. Probar que existe
        Usuario recuperado = dao.login("test@junit.com", "1234");
        assertNotNull(recuperado, "El usuario debería haberse guardado");
        assertEquals("JUnit Test", recuperado.getNombre());
        dao.borrar("test@junit.com");

        // 4. Verificar que ya no existe
        assertNull(dao.login("test@junit.com", "1234"));
    }

    @Test
    void testListar() {
        List<Usuario> lista = dao.listarTodos();
        assertNotNull(lista);
        assertFalse(lista.isEmpty(), "La lista debería tener al menos un usuario");
    }
}