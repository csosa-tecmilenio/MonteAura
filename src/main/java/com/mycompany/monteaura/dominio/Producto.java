package com.mycompany.monteaura.dominio;

/** Producto terminado de Monte Aura (vela, aromatizante, etc.) con su receta. */
public class Producto {

    private final int id;
    private final String nombre;
    private final Receta receta;
    private int existencia;

    public Producto(int id, String nombre, Receta receta) {
        if (nombre == null || nombre.isBlank()) {
            throw new InventarioException("El nombre del producto es obligatorio");
        }
        if (receta == null || receta.estaVacia()) {
            throw new InventarioException("El producto debe tener una receta con al menos un insumo");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.receta = receta;
    }

    public void agregarPiezas(int piezas) {
        if (piezas <= 0) {
            throw new InventarioException("Las piezas deben ser mayor a cero");
        }
        existencia += piezas;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Receta getReceta() { return receta; }
    public int getExistencia() { return existencia; }
}
