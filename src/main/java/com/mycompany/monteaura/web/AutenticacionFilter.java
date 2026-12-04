package com.mycompany.monteaura.web;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Protege todas las pantallas bajo /app: si no hay una sesión iniciada
 * (o ya expiró) redirige al inicio de sesión (RF-01 y RF-02).
 */
@WebFilter("/*")
public class AutenticacionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain cadena)
            throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");
        HttpServletRequest peticion = (HttpServletRequest) req;
        HttpServletResponse respuesta = (HttpServletResponse) res;

        String ruta = peticion.getRequestURI().substring(peticion.getContextPath().length());
        if (ruta.startsWith("/app/")) {
            HttpSession sesion = peticion.getSession(false);
            if (sesion == null || sesion.getAttribute("usuario") == null) {
                respuesta.sendRedirect(peticion.getContextPath() + "/login");
                return;
            }
        }
        cadena.doFilter(req, res);
    }
}
