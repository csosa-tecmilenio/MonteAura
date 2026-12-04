package com.mycompany.monteaura.web;

import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.dominio.Producto;
import com.mycompany.monteaura.servicio.ProduccionService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** RF-07 y RF-08: registrar producción (descuenta insumos) y consultar producto terminado. */
@WebServlet("/app/produccion")
public class ProduccionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Servicios servicios = Servicios.de(getServletContext());
        req.setAttribute("productos", servicios.produccion().listarProductos());
        req.setAttribute("alertas", servicios.inventario().insumosEnMinimo());
        req.getRequestDispatcher("/WEB-INF/vistas/produccion.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        ProduccionService produccion = Servicios.de(getServletContext()).produccion();
        HttpSession sesion = req.getSession();
        try {
            int productoId = Formularios.entero(req.getParameter("productoId"), "producto");
            int piezas = Formularios.entero(req.getParameter("piezas"), "piezas");
            Producto producto = produccion.buscarProducto(productoId);
            produccion.registrarProduccion(productoId, piezas);
            sesion.setAttribute("mensaje", "Producción registrada: " + piezas + " pieza(s) de " + producto.getNombre());
        } catch (InventarioException e) {
            sesion.setAttribute("error", e.getMessage());
        }
        res.sendRedirect(req.getContextPath() + "/app/produccion");
    }
}
