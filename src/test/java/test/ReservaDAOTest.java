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
     * Se ejecuta antes de CADA método @Test.
     */

    @BeforeEach
    public void setUp() throws Exception {
        reservaDAO = new ReservaDAO();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            // Desactivamos la verificación de claves foráneas para poder limpiar las tablas en orden
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");
            st.executeUpdate("DELETE FROM reserva");
            st.executeUpdate("DELETE FROM recurso");
            st.executeUpdate("DELETE FROM USUARIONORMAL");
            st.executeUpdate("DELETE FROM usuario");

            // Re-insertamos los registros "padre" necesarios para mantener la integridad referencial
            // Esto asegura que al insertar una reserva, los IDs de recurso y usuario existan.
            st.executeUpdate("INSERT INTO recurso (id_recurso, nombre) VALUES (" + ID_RECURSO_TEST + ", 'Aula Magna')");
            st.executeUpdate("INSERT INTO usuario (id_usuario, correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) " +
                    "VALUES (" + ID_USUARIO_TEST + ", 'test@correo.com', '1234', 'Usuario Test', '2000-01-01', 'Normal')");
            st.executeUpdate("INSERT INTO USUARIONORMAL (id_usuario) VALUES (" + ID_USUARIO_TEST + ")");

            // Reactivamos la verificación de claves foráneas
            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");
        }
    }

    @Test
    @Order(1) // Ordenamos la ejecución
    @DisplayName("1. Debería insertar una reserva y listarla")
    public void testInsertarYListar() {
        // Creamos un objeto de prueba
        Reserva r = new Reserva(
                ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "Examen intermodular", "Traer portátiles"
        );

        // Probamos la inserción
        reservaDAO.insertar(r);

        // Verificamos que realmente se haya insertado y sea recuperable
        List<Reserva> lista = reservaDAO.listarTodos();
        assertEquals(1, lista.size(), "Debería existir exactamente una reserva.");

        Reserva guardada = lista.get(0);
        assertEquals("Examen intermodular", guardada.getMotivo());
    }

    @Test
    @Order(2)
    @DisplayName("2. Debería actualizar los datos de una reserva")
    public void testActualizar() {
        // Insertamos primero para tener algo que actualizar
        Reserva r = new Reserva(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "Original", "Ninguna");
        reservaDAO.insertar(r);


        r.setMotivo("Modificado");
        r.setNumeroPlazas(45);


        Reserva modificada = reservaDAO.listarTodos().get(0);
        assertEquals("Modificado", modificada.getMotivo());
        assertEquals(45, modificada.getNumeroPlazas());
    }

    @Test
    @Order(3)
    @DisplayName("3. Debería borrar una reserva por su clave compuesta")
    public void testBorrar() {
        // Insertamos un registro para asegurar que el borrado funciona sobre datos existentes
        Reserva r = new Reserva(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "A Borrar", "Ninguna");
        reservaDAO.insertar(r);

        // Ejecutamos el borrado por la clave compuesta (Recurso + ID local)
        reservaDAO.borrar(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST);

        // Validamos que el listado esté vacío tras el borrado
        assertTrue(reservaDAO.listarTodos().isEmpty(), "La base de datos debería estar vacía tras el borrado.");
    }
}