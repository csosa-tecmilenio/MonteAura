package com.mycompany.monteaura.web;

import com.mycompany.monteaura.dominio.CategoriaInsumo;
import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.Receta;
import com.mycompany.monteaura.servicio.InventarioService;
import com.mycompany.monteaura.servicio.ProduccionService;
import com.mycompany.monteaura.servicio.UsuarioService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Se ejecuta al desplegar la aplicación: crea los servicios, el usuario
 * inicial y (opcionalmente) datos de ejemplo.
 *
 * Configuración (variable de entorno o propiedad del sistema):
 *   MONTEAURA_USUARIO         usuario inicial        (por defecto: admin)
 *   MONTEAURA_CLAVE           contraseña inicial     (por defecto: MonteAura2026)
 *   MONTEAURA_DATOS_EJEMPLO   "no" para iniciar vacío (por defecto: si)
 */
@WebListener
public class Contexto implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        UsuarioService usuarios = new UsuarioService();
        usuarios.crearUsuario(valor("MONTEAURA_USUARIO", "admin"), valor("MONTEAURA_CLAVE", "MonteAura2026"));

        InventarioService inventario = new InventarioService();
        ProduccionService produccion = new ProduccionService(inventario);
        if (!"no".equalsIgnoreCase(valor("MONTEAURA_DATOS_EJEMPLO", "si"))) {
            cargarDatosDeEjemplo(inventario, produccion);
        }
        evento.getServletContext().setAttribute(Servicios.ATRIBUTO, new Servicios(usuarios, inventario, produccion));
    }

    /** Datos ficticios para probar el sistema; no son datos reales de Monte Aura. */
    static void cargarDatosDeEjemplo(InventarioService inventario, ProduccionService produccion) {
        Insumo cera = inventario.crearInsumo("Cera de soya", CategoriaInsumo.CERA, "kg", 5);
        Insumo mecha = inventario.crearInsumo("Mecha de algodón", CategoriaInsumo.MECHA, "pieza", 50);
        Insumo fragancia = inventario.crearInsumo("Fragancia de lavanda", CategoriaInsumo.FRAGANCIA, "ml", 500);
        Insumo envase = inventario.crearInsumo("Envase de vidrio 200 ml", CategoriaInsumo.ENVASE, "pieza", 30);
        inventario.registrarEntrada(cera.getId(), 20);
        inventario.registrarEntrada(mecha.getId(), 200);
        inventario.registrarEntrada(fragancia.getId(), 2000);
        inventario.registrarEntrada(envase.getId(), 40);
        produccion.crearProducto("Vela de lavanda 200 ml", new Receta()
                .agregar(cera.getId(), 0.15)
                .agregar(mecha.getId(), 1)
                .agregar(fragancia.getId(), 15)
                .agregar(envase.getId(), 1));
    }

    private static String valor(String nombre, String porDefecto) {
        String v = System.getProperty(nombre);
        if (v == null || v.isBlank()) {
            v = System.getenv(nombre);
        }
        return (v == null || v.isBlank()) ? porDefecto : v;
    }
}
