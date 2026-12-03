package com.mycompany.monteaura.dominio;

/** Materia prima o material de empaque usado en la producción. */
public class Insumo {

    private final int id;
    private final String nombre;
    private final CategoriaInsumo categoria;
    private final String unidad;
    private final double stockMinimo;
    private double existencia;

    public Insumo(int id, String nombre, CategoriaInsumo categoria, String unidad, double stockMinimo) {
        if (nombre == null || nombre.isBlank()) {
            throw new InventarioException("El nombre del insumo es obligatorio");
        }
        if (categoria == null) {
            throw new InventarioException("La categoría del insumo es obligatoria");
        }
        if (unidad == null || unidad.isBlank()) {
            throw new InventarioException("La unidad del insumo es obligatoria");
        }
        if (stockMinimo < 0) {
            throw new InventarioException("El stock mínimo no puede ser negativo");
        }
        this.id = id;
        this.nombre = nombre.trim();
        this.categoria = categoria;
        this.unidad = unidad.trim();
        this.stockMinimo = stockMinimo;
    }

    public void agregar(double cantidad) {
        validarCantidad(cantidad);
        existencia += cantidad;
    }

    public void retirar(double cantidad) {
        validarCantidad(cantidad);
        if (cantidad > existencia) {
            throw new InventarioException("Existencia insuficiente de " + nombre
                    + ": hay " + existencia + " " + unidad + " y se requieren " + cantidad);
        }
        existencia -= cantidad;
    }

    /** Un insumo está en nivel mínimo cuando su existencia es menor o igual al stock mínimo. */
    public boolean estaEnMinimo() {
        return existencia <= stockMinimo;
    }

    private static void validarCantidad(double cantidad) {
        if (cantidad <= 0) {
            throw new InventarioException("La cantidad debe ser mayor a cero");
        }
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public CategoriaInsumo getCategoria() { return categoria; }
    public String getUnidad() { return unidad; }
    public double getStockMinimo() { return stockMinimo; }
    public double getExistencia() { return existencia; }
}
