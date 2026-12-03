package com.mycompany.monteaura.servicio;

import com.mycompany.monteaura.dominio.CategoriaInsumo;
import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Catálogo y existencias de insumos (RF-03, RF-04 y RF-05).
 * En esta versión Beta los datos viven en memoria; la persistencia en base de datos
 * se agrega en una tarea posterior.
 */
public class InventarioService {

    private final Map<Integer, Insumo> insumos = new LinkedHashMap<>();
    private int siguienteId = 1;

    public Insumo crearInsumo(String nombre, CategoriaInsumo categoria, String unidad, double stockMinimo) {
        Insumo insumo = new Insumo(siguienteId, nombre, categoria, unidad, stockMinimo);
        insumos.put(siguienteId, insumo);
        siguienteId++;
        return insumo;
    }

    public Insumo buscar(int id) {
        Insumo insumo = insumos.get(id);
        if (insumo == null) {
            throw new InventarioException("No existe el insumo con id " + id);
        }
        return insumo;
    }

    public List<Insumo> listar() {
        return new ArrayList<>(insumos.values());
    }

    public void eliminar(int id) {
        buscar(id);
        insumos.remove(id);
    }

    public void registrarEntrada(int id, double cantidad) {
        buscar(id).agregar(cantidad);
    }

    public void registrarSalida(int id, double cantidad) {
        buscar(id).retirar(cantidad);
    }

    /** Insumos cuya existencia es menor o igual a su stock mínimo (RF-05). */
    public List<Insumo> insumosEnMinimo() {
        List<Insumo> alertas = new ArrayList<>();
        for (Insumo insumo : insumos.values()) {
            if (insumo.estaEnMinimo()) {
                alertas.add(insumo);
            }
        }
        return alertas;
    }
}
