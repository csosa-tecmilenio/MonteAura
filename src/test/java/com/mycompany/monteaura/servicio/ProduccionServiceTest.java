package com.mycompany.monteaura.servicio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.mycompany.monteaura.dominio.CategoriaInsumo;
import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.dominio.Producto;
import com.mycompany.monteaura.dominio.Receta;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProduccionServiceTest {

    private InventarioService inventario;
    private ProduccionService produccion;
    private Insumo cera;
    private Insumo mecha;
    private Producto vela;

    @BeforeEach
    void preparar() {
        inventario = new InventarioService();
        produccion = new ProduccionService(inventario);
        cera = inventario.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 1);
        mecha = inventario.crearInsumo("Mecha de algodón", CategoriaInsumo.MECHA, "pza", 5);
        inventario.registrarEntrada(cera.getId(), 10);
        inventario.registrarEntrada(mecha.getId(), 40);
        // Una vela usa 0.25 kg de cera y 1 mecha.
        vela = produccion.crearProducto("Vela aromática",
                new Receta().agregar(cera.getId(), 0.25).agregar(mecha.getId(), 1));
    }

    @Test
    void produccionDescuentaInsumosYSumaProductoTerminado() {
        produccion.registrarProduccion(vela.getId(), 20);
        assertEquals(5, inventario.buscar(cera.getId()).getExistencia(), 0.0001);
        assertEquals(20, inventario.buscar(mecha.getId()).getExistencia(), 0.0001);
        assertEquals(20, produccion.existenciaProducto(vela.getId()));
    }

    @Test
    void siFaltaUnInsumoNoSeDescuentaNada() {
        // 50 piezas requieren 12.5 kg de cera, pero solo hay 10.
        assertThrows(InventarioException.class, () -> produccion.registrarProduccion(vela.getId(), 50));
        assertEquals(10, inventario.buscar(cera.getId()).getExistencia(), 0.0001);
        assertEquals(40, inventario.buscar(mecha.getId()).getExistencia(), 0.0001);
        assertEquals(0, produccion.existenciaProducto(vela.getId()));
    }

    @Test
    void rechazaPiezasNoPositivas() {
        assertThrows(InventarioException.class, () -> produccion.registrarProduccion(vela.getId(), 0));
    }

    @Test
    void elProductoNecesitaRecetaConInsumosExistentes() {
        assertThrows(InventarioException.class, () -> produccion.crearProducto("Sin receta", new Receta()));
        assertThrows(InventarioException.class,
                () -> produccion.crearProducto("Receta rota", new Receta().agregar(99, 1)));
    }

    @Test
    void produccionesSucesivasAcumulanExistencia() {
        produccion.registrarProduccion(vela.getId(), 10);
        produccion.registrarProduccion(vela.getId(), 5);
        assertEquals(15, produccion.existenciaProducto(vela.getId()));
        assertEquals(1, produccion.listarProductos().size());
    }
}
