package test;

import dao.RecursoDAO;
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

        dao.insertar("Monitor Test", "4K Ultra HD");
        dao.insertar("Teclado Test", "Mecánico RGB");

        List<Recurso> lista = dao.listar();


        System.out.println("--- LISTADO DE RECURSOS EN TEST ---");
        lista.forEach(r -> System.out.println("ID: " + r.getId() + " | Nombre: " + r.getNombre()));
        System.out.println("----------------------------------");


        assertNotNull(lista);
        assertFalse(lista.isEmpty(), "La lista debe tener datos");


        for (Recurso r : lista) {
            if (r.getNombre().contains("Test")) {
                dao.borrar(r.getId());
            }
        }
    }
    @Test
    void testRecursoCompleto() {

        dao.insertar("Proyector Original", "Proyector de sala");

        // BUSCAR POR NOMBRE
        List<Recurso> resultados = dao.buscarPorNombre("Proyector Original");
        assertFalse(resultados.isEmpty(), "Debe encontrar el recurso por nombre");
        Recurso r = resultados.get(0);
        int idGenerado = r.getId();
        System.out.println("Encontrado: " + r.getNombre() + " con ID: " + idGenerado);

        // ACTUALIZAR
        Recurso modificado = new Recurso(idGenerado, "Proyector Modificado", "Nueva descripción");
        dao.actualizar(modificado);

        List<Recurso> lista = dao.listar();
        boolean existeModificado = lista.stream().anyMatch(rec -> rec.getNombre().equals("Proyector Modificado"));
        assertTrue(existeModificado, "El nombre debe haber cambiado en la base de datos");
        System.out.println(" Modificación verificada");

        dao.borrar(idGenerado);
    }

}