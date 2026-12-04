package com.mycompany.monteaura.dominio;

/** Error de negocio del inventario (datos inválidos o existencias insuficientes). */
public class InventarioException extends RuntimeException {

    public InventarioException(String mensaje) {
        super(mensaje);
    }
}
