package com.mycompany.monteaura.web;

import com.mycompany.monteaura.servicio.InventarioService;
import com.mycompany.monteaura.servicio.ProduccionService;
import com.mycompany.monteaura.servicio.UsuarioService;
import jakarta.servlet.ServletContext;

/** Servicios compartidos por toda la aplicación (viven en el ServletContext). */
public class Servicios {

    static final String ATRIBUTO = "monteaura.servicios";

    private final UsuarioService usuarios;
    private final InventarioService inventario;
    private final ProduccionService produccion;

    public Servicios(UsuarioService usuarios, InventarioService inventario, ProduccionService produccion) {
        this.usuarios = usuarios;
        this.inventario = inventario;
        this.produccion = produccion;
    }

    public static Servicios de(ServletContext contexto) {
        return (Servicios) contexto.getAttribute(ATRIBUTO);
    }

    public UsuarioService usuarios() { return usuarios; }
    public InventarioService inventario() { return inventario; }
    public ProduccionService produccion() { return produccion; }
}
