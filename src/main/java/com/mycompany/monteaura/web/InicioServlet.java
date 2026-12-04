package com.mycompany.monteaura.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Pantalla de inicio: resumen y alertas de insumos en mínimo. */
@WebServlet("/app/inicio")
public class InicioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Servicios servicios = Servicios.de(getServletContext());
        req.setAttribute("totalInsumos", servicios.inventario().listar().size());
        req.setAttribute("totalProductos", servicios.produccion().listarProductos().size());
        req.setAttribute("alertas", servicios.inventario().insumosEnMinimo());
        req.getRequestDispatcher("/WEB-INF/vistas/inicio.jsp").forward(req, res);
    }
}
