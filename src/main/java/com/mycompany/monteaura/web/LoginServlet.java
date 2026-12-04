package com.mycompany.monteaura.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** RF-01: inicio de sesión con usuario y contraseña. */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final int MINUTOS_DE_INACTIVIDAD = 30;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession sesion = req.getSession(false);
        if (sesion != null && sesion.getAttribute("usuario") != null) {
            res.sendRedirect(req.getContextPath() + "/app/inicio");
            return;
        }
        if (req.getParameter("salio") != null) {
            req.setAttribute("aviso", "Cerraste la sesión correctamente.");
        }
        req.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String usuario = req.getParameter("usuario");
        String clave = req.getParameter("clave");
        Servicios servicios = Servicios.de(getServletContext());

        if (servicios.usuarios().autenticar(usuario, clave)) {
            HttpSession sesion = req.getSession(true);
            req.changeSessionId();
            sesion.setAttribute("usuario", usuario.trim());
            sesion.setMaxInactiveInterval(MINUTOS_DE_INACTIVIDAD * 60);
            res.sendRedirect(req.getContextPath() + "/app/inicio");
        } else {
            req.setAttribute("error", "Usuario o contraseña incorrectos.");
            req.getRequestDispatcher("/WEB-INF/vistas/login.jsp").forward(req, res);
        }
    }
}
