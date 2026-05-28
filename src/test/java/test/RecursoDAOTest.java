package test;

import dao.RecursoDAO;
import model.Recurso;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Clase de Test para RecursoDAO.
 */

class RecursoDAOTest {
    private static RecursoDAO dao;

    @BeforeAll
    static void setup() {
        dao = new RecursoDAO();
    }

    /**
     * Verifica que los datos que enviamos son los que realmente se guardan
     * y que la eliminación borra permanentemente el registro.
     */

    @Test
    void testInsertarYBorrar() {
        String nombreTest = "Recurso de Prueba";
        String descTest = "Descripción";

        dao.insertar(nombreTest, descTest);

        List<Recurso> lista = dao.listar();
        Recurso recuperado = lista.stream()
                .filter(r -> r.getNombre().equals(nombreTest))
                .findFirst()
                .orElse(null);

        assertNotNull(recuperado, "El recurso debe haber sido guardado en BD.");
        assertEquals(descTest, recuperado.getDescripcion());

        // Eliminación
        dao.borrar(recuperado.getId());

        // Verificación post-borrado
        boolean existe = dao.listar().stream().anyMatch(r -> r.getId() == recuperado.getId());
        assertFalse(existe, "El recurso debería haber sido eliminado.");
    }

    /**
     * Test de listar
     */
    @Test
    void testListar() {
        dao.insertar("Monitor Test", "4K Ultra HD");
        dao.insertar("Teclado Test", "Mecánico RGB");

        List<Recurso> lista = dao.listar();

        assertNotNull(lista);
        assertFalse(lista.isEmpty(), "La lista no debería estar vacía.");

        // Limpieza de los datos de prueba
        lista.stream()
                .filter(r -> r.getNombre().contains("Test"))
                .forEach(r -> dao.borrar(r.getId()));
    }

    /**
     * Test de actualización: Verifica que los cambios se reflejan
     * correctamente en las columnas de la tabla de base de datos.
     */
    @Test
    void testRecursoCompleto() {
        dao.insertar("Proyector Original", "Proyector de sala");

        // Búsqueda por nombre
        List<Recurso> resultados = dao.buscarPorNombre("Proyector Original");
        assertFalse(resultados.isEmpty());

        Recurso r = resultados.get(0);
        int idGenerado = r.getId();

        // Actualización
        Recurso modificado = new Recurso(idGenerado, "Proyector Modificado", "Nueva descripción");
        dao.actualizar(modificado);

        // Verificación de cambio
        boolean existeModificado = dao.listar().stream()
                .anyMatch(rec -> rec.getNombre().equals("Proyector Modificado"));
        assertTrue(existeModificado, "El nombre debería haber cambiado tras el UPDATE.");

        dao.borrar(idGenerado);
    }
}