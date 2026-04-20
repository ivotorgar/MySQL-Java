package org.example.dao;

import org.example.model.Recurso;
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
    void testGestionRecurso() {
        dao.insertar("Proyector Test", "Desc Test");

        List<Recurso> lista = dao.listar();
        Recurso encontrado = lista.stream()
                .filter(r -> r.getNombre().equals("Proyector Test"))
                .findFirst()
                .orElse(null);

        assertNotNull(encontrado);

        dao.borrar(encontrado.getId());
    }
}