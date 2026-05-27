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

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReservaDAOTest {

    private ReservaDAO reservaDAO;
    private static final int ID_RECURSO_TEST = 1;
    private static final int ID_RESERVA_LOCAL_TEST = 101;
    private static final int ID_USUARIO_TEST = 1;

    @BeforeEach
    public void setUp() throws Exception {
        reservaDAO = new ReservaDAO();

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 0");
            st.executeUpdate("DELETE FROM reserva");
            st.executeUpdate("DELETE FROM recurso");
            st.executeUpdate("DELETE FROM USUARIONORMAL"); // 👈 Limpiamos también la tabla hija
            st.executeUpdate("DELETE FROM usuario");

            // 1. Insertamos el recurso de prueba
            st.executeUpdate("INSERT INTO recurso (id_recurso, nombre) VALUES (" + ID_RECURSO_TEST + ", 'Aula Magna')");

            // 2. Insertamos el usuario en la tabla base
            st.executeUpdate("INSERT INTO usuario (id_usuario, correo_electronico, contrasena, nombre, fecha_nacimiento, tipo_usuario) " +
                    "VALUES (" + ID_USUARIO_TEST + ", 'test@correo.com', '1234', 'Usuario Test', '2000-01-01', 'Normal')");

            // 3. 🚀 ¡EL PASO CLAVE! Insertamos el mismo ID en la tabla específica que valida la reserva
            st.executeUpdate("INSERT INTO USUARIONORMAL (id_usuario) VALUES (" + ID_USUARIO_TEST + ")");

            st.executeUpdate("SET FOREIGN_KEY_CHECKS = 1");
        }
    }
    @Test
    @Order(1)
    @DisplayName("1. Debería insertar una reserva y listarla")
    public void testInsertarYListar() {
        Reserva r = new Reserva(
                ID_RECURSO_TEST,
                ID_RESERVA_LOCAL_TEST,
                ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15),
                Time.valueOf("10:00:00"),
                Time.valueOf("12:00:00"),
                new BigDecimal("25.50"),
                30,
                "Examen intermodular",
                "Traer portátiles"
        );

        reservaDAO.insertar(r);

        List<Reserva> lista = reservaDAO.listarTodos();
        assertEquals(1, lista.size());

        Reserva guardada = lista.get(0);
        assertEquals(ID_RECURSO_TEST, guardada.getIdRecurso());
        assertEquals(ID_RESERVA_LOCAL_TEST, guardada.getIdReservaLocal());
        assertEquals("Examen intermodular", guardada.getMotivo());
        assertEquals(new BigDecimal("25.50"), guardada.getCoste());
    }

    @Test
    @Order(2)
    @DisplayName("2. Debería actualizar los datos de una reserva")
    public void testActualizar() {
        // Insertamos la inicial
        Reserva r = new Reserva(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST, ID_USUARIO_TEST,
                LocalDate.of(2026, 6, 15), Time.valueOf("10:00:00"), Time.valueOf("12:00:00"),
                new BigDecimal("25.50"), 30, "Original", "Ninguna");
        reservaDAO.insertar(r);

        // Modificamos campos cambiando el motivo y las plazas
        r.setMotivo("Modificado");
        r.setNumeroPlazas(45);

        reservaDAO.actualizar(r);

        List<Reserva> lista = reservaDAO.listarTodos();
        Reserva modificada = lista.get(0);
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

        // Borramos usando los dos identificadores de la clave compuesta
        reservaDAO.borrar(ID_RECURSO_TEST, ID_RESERVA_LOCAL_TEST);

        List<Reserva> lista = reservaDAO.listarTodos();
        assertTrue(lista.isEmpty());
    }
}