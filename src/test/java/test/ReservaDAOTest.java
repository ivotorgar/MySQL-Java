package test;

import dao.DBConnection;
import dao.ReservaDAO;
import model.Reserva;
import org.junit.jupiter.api.*;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Clase de Pruebas para ReservaDAO.
 * Esta clase es crítica debido a que la tabla 'Reserva' depende de otras tablas (Recursos, Usuarios).
 */

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReservaDAOTest {

    private ReservaDAO reservaDAO;
    private static final int ID_RECURSO_TEST = 1;
    private static final int ID_RESERVA_LOCAL_TEST = 101;
    private static final int ID_USUARIO_TEST = 1;

    /**
     * Preparación:
     * Dado que la BD tiene restricciones de clave foránea, debemos insertar
     * los registros padre antes de poder insertar una reserva de prueba.
     */

    @BeforeEach
    public void setUp() throws Exception {
        reservaDAO = new ReservaDAO();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // Limpieza total evitando conflictos de restricciones
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");
            st.executeUpdate("DELETE FROM reserva");
            st.executeUpdate("DELETE FROM recurso");
            st.executeUpdate("DELETE FROM USUARIONORMAL");
            st.executeUpdate("DELETE FROM usuario");

            // Inserto los "Padres" necesarios para la integridad referencial
            st.executeUpdate("INSERT INTO recurso (id_recurso, nombre) VALUES (" + ID_RECURSO_TEST + ", 'Aula Magna')");
            st.executeUpdate("INSERT INTO usuario (id_usuario, correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) " +
                    "VALUES (" + ID_USUARIO_TEST + ", 'test@correo.com', '1234', 'Usuario Test', '2000-01-01', 'Normal')");
            st.executeUpdate("INSERT INTO USUARIONORMAL (id_usuario) VALUES (" + ID_USUARIO_TEST + ")");

            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");
        }
    }

    @Test
    @Order(1)
    @DisplayName("1. Debería insertar una reserva y listarla")
    public void testInsertarYListar() {
        Reserva r = new Reserva(
                ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "Examen intermodular", "Traer portátiles"
        );

        reservaDAO.insertar(r);

        List<Reserva> lista = reservaDAO.listarTodos();
        assertEquals(1, lista.size(), "Debería existir una reserva.");

        Reserva guardada = lista.get(0);
        assertEquals("Examen intermodular", guardada.getMotivo());
    }

    @Test
    @Order(2)
    @DisplayName("2. Debería actualizar los datos de una reserva")
    public void testActualizar() {
        Reserva r = new Reserva(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "Original", "Ninguna");
        reservaDAO.insertar(r);

        // Actualizamos los campos
        r.setMotivo("Modificado");
        r.setNumeroPlazas(45);
        reservaDAO.actualizar(r);

        Reserva modificada = reservaDAO.listarTodos().get(0);
        assertEquals("Modificado", modificada.getMotivo());
        assertEquals(45, modificada.getNumeroPlazas());
    }

    @Test
    @Order(3)
    @DisplayName("3. Debería borrar una reserva por su clave compuesta")
    public void testBorrar() {
        Reserva r = new Reserva(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "A Borrar", "Ninguna");
        reservaDAO.insertar(r);

        reservaDAO.borrar(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST);

        assertTrue(reservaDAO.listarTodos().isEmpty(), "La base de datos debería estar vacía.");
    }
}