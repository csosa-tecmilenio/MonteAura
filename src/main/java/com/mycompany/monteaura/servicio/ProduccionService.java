package com.mycompany.monteaura.servicio;

import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.dominio.Producto;
import com.mycompany.monteaura.dominio.Receta;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Productos, recetas y registro de producción (RF-06, RF-07 y RF-08). */
public class ProduccionService {

    private final InventarioService inventario;
    private final Map<Integer, Producto> productos = new LinkedHashMap<>();
    private int siguienteId = 1;

    public ProduccionService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public Producto crearProducto(String nombre, Receta receta) {
        if (receta != null) {
            // Cada insumo de la receta debe existir en el catálogo.
            for (int insumoId : receta.getCantidadPorPieza().keySet()) {
                inventario.buscar(insumoId);
            }
        }
        Producto producto = new Producto(siguienteId, nombre, receta);
        productos.put(siguienteId, producto);
        siguienteId++;
        return producto;
    }

    public Producto buscarProducto(int id) {
        Producto producto = productos.get(id);
        if (producto == null) {
            throw new InventarioException("No existe el producto con id " + id);
        }
        return producto;
    }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos.values());
    }

    /** Existencias de producto terminado (RF-08). */
    public int existenciaProducto(int productoId) {
        return buscarProducto(productoId).getExistencia();
    }

    /**
     * Registra una producción: descuenta los insumos de la receta y suma las piezas
     * al producto terminado. Primero valida que alcancen todos los insumos, de modo
     * que si falta alguno no se descuenta nada.
     */
    public void registrarProduccion(int productoId, int piezas) {
        if (piezas <= 0) {
            throw new InventarioException("Las piezas a producir deben ser mayor a cero");
        }
        Producto producto = buscarProducto(productoId);
        Map<Integer, Double> receta = producto.getReceta().getCantidadPorPieza();

        for (Map.Entry<Integer, Double> linea : receta.entrySet()) {
            Insumo insumo = inventario.buscar(linea.getKey());
            double requerido = linea.getValue() * piezas;
            if (requerido > insumo.getExistencia()) {
                throw new InventarioException("Existencia insuficiente de " + insumo.getNombre()
                        + ": hay " + insumo.getExistencia() + " " + insumo.getUnidad()
                        + " y se requieren " + requerido);
            }
        }
        for (Map.Entry<Integer, Double> linea : receta.entrySet()) {
            inventario.registrarSalida(linea.getKey(), linea.getValue() * piezas);
        }
        producto.agregarPiezas(piezas);
    }
}
