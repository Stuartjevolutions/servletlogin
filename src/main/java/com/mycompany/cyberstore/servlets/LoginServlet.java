package com.mycompany.cyberstore.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");

        String url = "jdbc:mysql://localhost:3306/servletlogin";
        String dbUser = "root";
        String dbPassword = "";

        try {
            // Cargar driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conexión
            Connection conexion = DriverManager.getConnection(url, dbUser, dbPassword);

            // Consulta segura
            String sql = "SELECT * FROM usuarios WHERE usuario=? AND password=?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Crear sesión
                HttpSession session = request.getSession();
                session.setAttribute("usuario", usuario);

                // Redirigir
                response.sendRedirect("panel.jsp");
            } else {
                response.sendRedirect("index.html");
            }

            // Cerrar recursos
            rs.close();
            ps.close();
            conexion.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error en el servidor");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}