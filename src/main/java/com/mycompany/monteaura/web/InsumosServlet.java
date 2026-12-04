package com.mycompany.monteaura.web;

import com.mycompany.monteaura.dominio.CategoriaInsumo;
import com.mycompany.monteaura.dominio.Insumo;
import com.mycompany.monteaura.dominio.InventarioException;
import com.mycompany.monteaura.servicio.InventarioService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** RF-03, RF-04 y RF-05: catálogo de insumos, entradas, salidas y alerta de mínimo. */
@WebServlet("/app/insumos")
public class InsumosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        InventarioService inventario = Servicios.de(getServletContext()).inventario();
        req.setAttribute("insumos", inventario.listar());
        req.setAttribute("categorias", CategoriaInsumo.values());
        req.getRequestDispatcher("/WEB-INF/vistas/insumos.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        InventarioService inventario = Servicios.de(getServletContext()).inventario();
        HttpSession sesion = req.getSession();
        try {
            String accion = Formularios.requerido(req.getParameter("accion"), "acción");
            switch (accion) {
                case "crear":
                    Insumo nuevo = inventario.crearInsumo(
                            Formularios.requerido(req.getParameter("nombre"), "nombre"),
                            categoria(req.getParameter("categoria")),
                            Formularios.requerido(req.getParameter("unidad"), "unidad"),
                            Formularios.decimal(req.getParameter("stockMinimo"), "stock mínimo"));
                    sesion.setAttribute("mensaje", "Insumo creado: " + nuevo.getNombre());
                    break;
                case "entrada":
                    inventario.registrarEntrada(Formularios.entero(req.getParameter("id"), "id"),
                            Formularios.decimal(req.getParameter("cantidad"), "cantidad"));
                    sesion.setAttribute("mensaje", "Entrada registrada");
                    break;
                case "salida":
                    inventario.registrarSalida(Formularios.entero(req.getParameter("id"), "id"),
                            Formularios.decimal(req.getParameter("cantidad"), "cantidad"));
                    sesion.setAttribute("mensaje", "Salida registrada");
                    break;
                case "eliminar":
                    inventario.eliminar(Formularios.entero(req.getParameter("id"), "id"));
                    sesion.setAttribute("mensaje", "Insumo eliminado");
                    break;
                default:
                    throw new InventarioException("Acción no válida");
            }
        } catch (InventarioException e) {
            sesion.setAttribute("error", e.getMessage());
        }
        res.sendRedirect(req.getContextPath() + "/app/insumos");
    }

    private static CategoriaInsumo categoria(String texto) {
        try {
            return CategoriaInsumo.valueOf(Formularios.requerido(texto, "categoría"));
        } catch (IllegalArgumentException e) {
            throw new InventarioException("La categoría no es válida");
        }
    }
}
