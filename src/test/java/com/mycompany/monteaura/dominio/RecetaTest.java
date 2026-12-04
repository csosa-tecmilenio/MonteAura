package com.mycompany.monteaura.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RecetaTest {

    @Test
    void guardaCantidadPorInsumo() {
        Receta receta = new Receta().agregar(1, 0.25).agregar(2, 1);
        assertEquals(0.25, receta.getCantidadPorPieza().get(1), 0.0001);
        assertEquals(2, receta.getCantidadPorPieza().size());
    }

    @Test
    void rechazaCantidadesNoPositivas() {
        assertThrows(InventarioException.class, () -> new Receta().agregar(1, 0));
    }

    @Test
    void recetaNuevaEstaVacia() {
        assertTrue(new Receta().estaVacia());
    }
}
