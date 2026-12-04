package com.mycompany.monteaura.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.servicio.InventarioService;
import com.mycompany.monteaura.servicio.ProduccionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Comprueba el flujo que se muestra en el demo, sin necesidad de servidor. */
class ContextoTest {

    private InventarioService inventario;
    private ProduccionService produccion;

    @BeforeEach
    void preparar() {
        inventario = new InventarioService();
        produccion = new ProduccionService(inventario);
        Contexto.cargarDatosDeEjemplo(inventario, produccion);
    }

    @Test
    void losDatosDeEjemploNoEmpiezanEnAlerta() {
        assertEquals(4, inventario.listar().size());
        assertEquals(1, produccion.listarProductos().size());
        assertTrue(inventario.insumosEnMinimo().isEmpty());
    }

    @Test
    void producirVeintePiezasDescuentaInsumosYActivaLaAlertaDeEnvases() {
        int productoId = produccion.listarProductos().get(0).getId();
        produccion.registrarProduccion(productoId, 20);
        assertEquals(20, produccion.existenciaProducto(productoId));
        assertEquals(1, inventario.insumosEnMinimo().size());
        assertEquals("Envase de vidrio 200 ml", inventario.insumosEnMinimo().get(0).getNombre());
    }

    @Test
    void noSePuedeProducirMasDeLoQueAlcanzanLosInsumos() {
        int productoId = produccion.listarProductos().get(0).getId();
        assertThrows(InventarioException.class, () -> produccion.registrarProduccion(productoId, 500));
        assertEquals(0, produccion.existenciaProducto(productoId));
        assertFalse(inventario.listar().isEmpty());
    }
}
