package com.mycompany.monteaura.web;

import com.mycompany.monteaura.dominio.InventarioException;

/** Utilidades para leer los datos de los formularios. */
final class Formularios {

    private Formularios() { }

    static double decimal(String texto, String campo) {
        try {
            return Double.parseDouble(requerido(texto, campo).replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InventarioException("El campo \"" + campo + "\" debe ser un número");
        }
    }

    static int entero(String texto, String campo) {
        try {
            return Integer.parseInt(requerido(texto, campo));
        } catch (NumberFormatException e) {
            throw new InventarioException("El campo \"" + campo + "\" debe ser un número entero");
        }
    }

    static String requerido(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new InventarioException("El campo \"" + campo + "\" es obligatorio");
        }
        return texto.trim();
    }
}
