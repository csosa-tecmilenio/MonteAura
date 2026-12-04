package com.mycompany.monteaura.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.mycompany.monteaura.dominio.CategoriaInsumo;
import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InventarioServiceTest {

    private InventarioService servicio;

    @BeforeEach
    void preparar() {
        servicio = new InventarioService();
    }

    @Test
    void creaYListaInsumosConIdConsecutivo() {
        Insumo cera = servicio.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 5);
        Insumo mecha = servicio.crearInsumo("Mecha de algodón", CategoriaInsumo.MECHA, "pza", 20);
        assertEquals(1, cera.getId());
        assertEquals(2, mecha.getId());
        assertEquals(2, servicio.listar().size());
    }

    @Test
    void registraEntradasYSalidas() {
        Insumo cera = servicio.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 5);
        servicio.registrarEntrada(cera.getId(), 30);
        servicio.registrarSalida(cera.getId(), 12);
        assertEquals(18, servicio.buscar(cera.getId()).getExistencia(), 0.0001);
    }

    @Test
    void alertaSoloLosInsumosEnMinimo() {
        Insumo cera = servicio.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 5);
        Insumo mecha = servicio.crearInsumo("Mecha de algodón", CategoriaInsumo.MECHA, "pza", 20);
        servicio.registrarEntrada(cera.getId(), 50);
        servicio.registrarEntrada(mecha.getId(), 10);
        List<Insumo> alertas = servicio.insumosEnMinimo();
        assertEquals(1, alertas.size());
        assertEquals("Mecha de algodón", alertas.get(0).getNombre());
    }

    @Test
    void eliminaInsumos() {
        Insumo cera = servicio.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 5);
        servicio.eliminar(cera.getId());
        assertThrows(InventarioException.class, () -> servicio.buscar(cera.getId()));
    }

    @Test
    void falla_conInsumoInexistente() {
        assertThrows(InventarioException.class, () -> servicio.registrarEntrada(99, 1));
    }
}
