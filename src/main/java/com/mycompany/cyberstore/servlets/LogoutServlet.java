package com.mycompany.cyberstore.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtener la sesión actual
        HttpSession session = request.getSession();

        // 2. Invalidar sesión (cerrarla)
        session.invalidate();

        // 3. Redirigir al login
        response.sendRedirect("index.html");
    }
}