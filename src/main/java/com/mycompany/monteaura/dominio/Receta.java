package com.mycompany.monteaura.dominio;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Insumos y cantidad que se requieren para fabricar una pieza de un producto. */
public class Receta {

    private final Map<Integer, Double> cantidadPorPieza = new LinkedHashMap<>();

    public Receta agregar(int insumoId, double cantidad) {
        if (cantidad <= 0) {
            throw new InventarioException("La cantidad de la receta debe ser mayor a cero");
        }
        cantidadPorPieza.put(insumoId, cantidad);
        return this;
    }

    /** Mapa de solo lectura: id de insumo -> cantidad requerida por pieza. */
    public Map<Integer, Double> getCantidadPorPieza() {
        return Collections.unmodifiableMap(cantidadPorPieza);
    }

    public boolean estaVacia() {
        return cantidadPorPieza.isEmpty();
    }
}
