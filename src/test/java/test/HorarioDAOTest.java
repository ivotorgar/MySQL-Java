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

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class HorarioDAOTest {

    private HorarioDAO horarioDAO;
    private static final int ID_RECURSO_PRUEBA = 1;

    @BeforeEach
    public void setUp() throws Exception {
        horarioDAO = new HorarioDAO();

        // Limpieza de tablas antes de cada test para que no se alteren entre sí
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // Desactivamos restricciones momentáneamente para limpiar en orden seguro
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");
            st.executeUpdate("DELETE FROM disponibleen");
            st.executeUpdate("DELETE FROM horario");
            st.executeUpdate("DELETE FROM recurso");

            // Insertamos el recurso obligatorio para cumplir la clave foránea (id_recurso)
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

        // Probamos tu método insertar con los parámetros que pide
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Lunes", inicio, fin);

        // Probamos tu método listarTodos
        List<horario> lista = horarioDAO.listarTodos();

        // Verificaciones
        assertEquals(1, lista.size(), "Debería haber 1 horario en la base de datos.");
        horario h = lista.get(0);

        // Comprobamos que los getters de tu modelo devuelven lo correcto
        assertEquals(ID_RECURSO_PRUEBA, h.getIdRecurso());
        assertEquals("Lunes", h.getDiaSemana());
        assertEquals(inicio.toString(), h.getHoraInicio().toString());
        assertEquals(fin.toString(), h.getHoraFin().toString());
    }

    @Test
    @Order(2)
    @DisplayName("2. Debería buscar horarios asociados a un recurso específico")
    public void testBuscarPorRecurso() {
        // Insertamos dos horarios para el mismo recurso usando tu método
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Martes", Time.valueOf("16:00:00"), Time.valueOf("18:00:00"));
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Miércoles", Time.valueOf("19:00:00"), Time.valueOf("21:00:00"));

        // Probamos tu método buscarPorRecurso
        List<horario> lista = horarioDAO.buscarPorRecurso(ID_RECURSO_PRUEBA);

        assertEquals(2, lista.size(), "El recurso debería devolver sus 2 horarios asignados.");
        assertEquals("Martes", lista.get(0).getDiaSemana());
        assertEquals("Miércoles", lista.get(1).getDiaSemana());
    }

    @Test
    @Order(3)
    @DisplayName("3. Debería actualizar un horario existente")
    public void testActualizarHorario() {
        // 1. Insertamos un horario base
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Jueves", Time.valueOf("09:00:00"), Time.valueOf("11:00:00"));

        // 2. Lo listamos para recuperar el 'id_horario' autoincremental que ha generado MariaDB
        List<horario> listaOriginal = horarioDAO.listarTodos();
        horario horarioGuardado = listaOriginal.get(0);

        // 3. Creamos el objeto con tu constructor 'public horario(id, idRecurso, diaSemana, horaInicio, horaFin)'
        // Cambiamos el día a Viernes y las horas
        horario horarioModificado = new horario(
                horarioGuardado.getId(), // Pasamos el ID real que recuperamos
                ID_RECURSO_PRUEBA,
                "Viernes",
                Time.valueOf("10:00:00"),
                Time.valueOf("12:00:00")
        );

        // 4. Probamos tu método actualizar pasándole el objeto 'horario'
        horarioDAO.actualizar(horarioModificado);

        // 5. Comprobamos que el cambio se ha consolidado en la BD
        List<horario> listaModificada = horarioDAO.listarTodos();
        horario hActualizado = listaModificada.get(0);

        assertEquals("Viernes", hActualizado.getDiaSemana());
        assertEquals("10:00:00", hActualizado.getHoraInicio().toString());
        assertEquals("12:00:00", hActualizado.getHoraFin().toString());
    }

    @Test
    @Order(4)
    @DisplayName("4. Debería eliminar un horario por su ID")
    public void testBorrarHorario() {
        // Insertamos un horario provisional
        horarioDAO.insertar(ID_RECURSO_PRUEBA, "Viernes", Time.valueOf("15:00:00"), Time.valueOf("17:00:00"));

        // Lo recuperamos para conocer su ID autoincremental
        List<horario> listaAntes = horarioDAO.listarTodos();
        horario horarioABorrar = listaAntes.get(0);

        // Probamos tu método borrar con el id extraído
        horarioDAO.borrar(horarioABorrar.getId());

        // Verificamos que la tabla vuelve a estar vacía
        List<horario> listaDespues = horarioDAO.listarTodos();
        assertTrue(listaDespues.isEmpty(), "La lista de horarios debería estar vacía tras el borrado.");
    }
}