package com.mycompany.monteaura.web;

import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.dominio.Producto;
import com.mycompany.monteaura.dominio.Receta;
import com.mycompany.monteaura.servicio.InventarioService;
import com.mycompany.monteaura.servicio.ProduccionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** RF-06: productos y recetas (qué insumos y cuánto lleva cada pieza). */
@WebServlet("/app/productos")
public class ProductosServlet extends HttpServlet {

    /** Fila para mostrar un producto con su receta ya escrita en texto. */
    public static class FilaProducto {
        private final int id;
        private final String nombre;
        private final int existencia;
        private final List<String> ingredientes;

        FilaProducto(int id, String nombre, int existencia, List<String> ingredientes) {
            this.id = id;
            this.nombre = nombre;
            this.existencia = existencia;
            this.ingredientes = ingredientes;
        }

        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public int getExistencia() { return existencia; }
        public List<String> getIngredientes() { return ingredientes; }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Servicios servicios = Servicios.de(getServletContext());
        InventarioService inventario = servicios.inventario();
        List<FilaProducto> filas = new ArrayList<>();
        for (Producto p : servicios.produccion().listarProductos()) {
            List<String> ingredientes = new ArrayList<>();
            for (Map.Entry<Integer, Double> e : p.getReceta().getCantidadPorPieza().entrySet()) {
                Insumo insumo = inventario.buscar(e.getKey());
                ingredientes.add(insumo.getNombre() + ": " + formato(e.getValue()) + " " + insumo.getUnidad());
            }
            filas.add(new FilaProducto(p.getId(), p.getNombre(), p.getExistencia(), ingredientes));
        }
        req.setAttribute("productos", filas);
        req.setAttribute("insumos", inventario.listar());
        req.getRequestDispatcher("/WEB-INF/vistas/productos.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Servicios servicios = Servicios.de(getServletContext());
        ProduccionService produccion = servicios.produccion();
        HttpSession sesion = req.getSession();
        try {
            String nombre = Formularios.requerido(req.getParameter("nombre"), "nombre");
            Receta receta = new Receta();
            for (Insumo insumo : servicios.inventario().listar()) {
                String cantidad = req.getParameter("cantidad_" + insumo.getId());
                if (cantidad != null && !cantidad.isBlank()) {
                    double valor = Formularios.decimal(cantidad, "cantidad de " + insumo.getNombre());
                    if (valor < 0) {
                        throw new InventarioException("La cantidad de " + insumo.getNombre() + " no puede ser negativa");
                    }
                    if (valor > 0) {
                        receta.agregar(insumo.getId(), valor);
                    }
                }
            }
            Producto producto = produccion.crearProducto(nombre, receta);
            sesion.setAttribute("mensaje", "Producto creado: " + producto.getNombre());
        } catch (InventarioException e) {
            // Se vuelve a mostrar el formulario con lo que el usuario ya había escrito.
            sesion.setAttribute("error", e.getMessage());
            doGet(req, res);
            return;
        }
        res.sendRedirect(req.getContextPath() + "/app/productos");
    }

    private static String formato(double valor) {
        return valor == Math.rint(valor) ? String.valueOf((long) valor) : String.valueOf(valor);
    }
}
