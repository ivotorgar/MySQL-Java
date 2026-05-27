package test;

import dao.DBConnection;
import dao.HorarioDAO;
import model.horario;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.Time;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Clase de Pruebas para HorarioDAO.
 * Su objetivo es automatizar la verificación de que el acceso a datos
 */

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class HorarioDAOTest {

    private HorarioDAO horarioDAO;
    private static final int ID_RECURSO_PRUEBA = 1;

    /**
     * El método @BeforeEach se ejecuta ANTES DE CADA test.
     * Es fundamental para asegurar que cada prueba empieza con una BD limpia
     */

    @BeforeEach
    public void setUp() throws Exception {
        horarioDAO = new HorarioDAO();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // Limpieza y preparación del entorno de prueba.
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 0"); // Ignorar llaves foráneas para poder borrar
            st.executeUpdate("DELETE FROM disponibleen");
            st.executeUpdate("DELETE FROM horario");
            st.executeUpdate("DELETE FROM recurso");

            // Insertamos datos básicos necesarios para que las reestricciones de la base de datos se cumplan
            st.executeUpdate("INSERT INTO recurso (id_recurso, nombre) VALUES (" + ID_RECURSO_PRUEBA + ", 'Aula de Pruebas')");
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");
        }
    }

    @Test
    @Order(1)
    @DisplayName("1. Debería insertar un horario y listarlo correctamente")
    public void testInsertarYListar() {
        Time inicio = Time.valueOf("08:00:00");
        Time fin = Time.valueOf("14:00:00");

        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Lunes", inicio, fin);

        List<horario> lista = horarioDAO.listarTodos();

        // Verificamos que el DAO devuelva lo que esperamos
        assertEquals(1, lista.size(), "Debería haber 1 horario en la base de datos.");
        horario h = lista.get(0);

        assertEquals(ID_RECURSO_PRUEBA, h.getIdRecurso());
        assertEquals("Lunes", h.getDiaSemana());
    }

    @Test
    @Order(2)
    @DisplayName("2. Debería buscar horarios asociados a un recurso específico")
    public void testBuscarPorRecurso() {
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Martes", Time.valueOf("16:00:00"), Time.valueOf("18:00:00"));
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Miércoles", Time.valueOf("19:00:00"), Time.valueOf("21:00:00"));

        List<horario> lista = horarioDAO.buscarPorRecurso(ID_RECURSO_PRUEBA);

        assertEquals(2, lista.size(), "El recurso debería devolver sus 2 horarios asignados.");
    }

    @Test
    @Order(3)
    @DisplayName("3. Debería actualizar un horario existente")
    public void testActualizarHorario() {
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Jueves", Time.valueOf("09:00:00"), Time.valueOf("11:00:00"));
        horario saved = horarioDAO.listarTodos().get(0);

        horario modified = new horario(saved.getId(), ID_RECURSO_PRUEBA, "Viernes",
                Time.valueOf("10:00:00"), Time.valueOf("12:00:00"));

        horarioDAO.actualizar(modified);

        horario updated = horarioDAO.listarTodos().get(0);
        assertEquals("Viernes", updated.getDiaSemana());
    }

    @Test
    @Order(4)
    @DisplayName("4. Debería eliminar un horario por su ID")
    public void testBorrarHorario() {
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Viernes", Time.valueOf("15:00:00"), Time.valueOf("17:00:00"));
        int idABorrar = horarioDAO.listarTodos().get(0).getId();

        horarioDAO.borrar(idABorrar);

        assertTrue(horarioDAO.listarTodos().isEmpty(), "La lista debería estar vacía tras borrar.");
    }
}