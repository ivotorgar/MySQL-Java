package dao;

import model.Recurso;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RecursoDAOTest {
    private static RecursoDAO dao;

    @BeforeAll
    static void setup() {
        dao = new RecursoDAO();
    }

    @Test
    void testInsertarYBorrar() {

        // 1. Datos de prueba
        String nombreTest = "Recurso de Prueba";
        String descTest = "Descripción";

        // 2. Insertar
        dao.insertar(nombreTest, descTest);

        // 3. Verificar que existe
        List<Recurso> lista = dao.listar();
        Recurso recuperado = null;
        for (Recurso r : lista) {
            if (r.getNombre().equals(nombreTest)) {
                recuperado = r;
                break;
            }
        }

        assertNotNull(recuperado, "El recurso debe estar guardado");
        assertEquals(descTest, recuperado.getDescripcion());

        // Borrar recurso
        int idABorrar = recuperado.getId();
        dao.borrar(idABorrar);

        // 5. Verificar que ya no existe en la lista
        List<Recurso> listaPostBorrado = dao.listar();
        boolean todaviaExiste = false;
        for (Recurso r : listaPostBorrado) {
            if (r.getId() == idABorrar) {
                todaviaExiste = true;
                break;
            }
        }
        assertFalse(todaviaExiste, "El recurso debe haber sido eliminado");
    }

    @Test
    void testListar() {

        dao.insertar("Test Listar", "Descripción temporal");

        // 2. Obtenemos la lista
        List<Recurso> lista = dao.listar();
        assertNotNull(lista, "La lista no debe ser null");
        assertFalse(lista.isEmpty(), "La lista debe tener al menos un recurso");

        // 4. Limpieza de BD
        for (Recurso r : lista) {
            if (r.getNombre().equals("Test Listar")) {
                dao.borrar(r.getId());
                break;
            }
        }
    }
}