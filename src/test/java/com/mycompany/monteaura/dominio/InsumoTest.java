package com.mycompany.monteaura.dominio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class InsumoTest {

    private Insumo cera() {
        return new Insumo(1, "Cera de soya", CategoriaInsumo.CERA, "kg", 5);
    }

    @Test
    void entradaYSalidaActualizanLaExistencia() {
        Insumo insumo = cera();
        insumo.agregar(20);
        insumo.retirar(8);
        assertEquals(12, insumo.getExistencia(), 0.0001);
    }

    @Test
    void noPermiteSacarMasDeLoQueHay() {
        Insumo insumo = cera();
        insumo.agregar(3);
        assertThrows(InventarioException.class, () -> insumo.retirar(4));
        assertEquals(3, insumo.getExistencia(), 0.0001);
    }

    @Test
    void rechazaCantidadesNoPositivas() {
        Insumo insumo = cera();
        assertThrows(InventarioException.class, () -> insumo.agregar(0));
        assertThrows(InventarioException.class, () -> insumo.retirar(-1));
    }

    @Test
    void detectaNivelMinimo() {
        Insumo insumo = cera();
        insumo.agregar(5);
        assertTrue(insumo.estaEnMinimo());
        insumo.agregar(1);
        assertFalse(insumo.estaEnMinimo());
    }

    @Test
    void validaDatosObligatorios() {
        assertThrows(InventarioException.class, () -> new Insumo(1, " ", CategoriaInsumo.CERA, "kg", 1));
        assertThrows(InventarioException.class, () -> new Insumo(1, "Mecha", null, "pza", 1));
        assertThrows(InventarioException.class, () -> new Insumo(1, "Mecha", CategoriaInsumo.MECHA, "pza", -1));
    }
}
