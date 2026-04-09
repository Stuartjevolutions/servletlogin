package com.mycompany.cyberstore.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.sql.*;

@WebServlet(name = "LoginServlet", urlPatterns = {"/login"})
public class LoginServlet extends HttpServlet {

    // Método principal que procesa GET y POST
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener datos del formulario
        String usuario = request.getParameter("usuario");
        String contrasena = request.getParameter("contrasena");

        // Datos de conexión a la base de datos
        String url = "jdbc:mysql://localhost:3306/servletlogin";
        String dbUser = "root";
        String dbPassword = "";

        try {
            // 1. Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Crear conexión
            Connection conexion = DriverManager.getConnection(url, dbUser, dbPassword);

            // 3. Consulta segura (evita SQL Injection)
            String sql = "SELECT * FROM usuarios WHERE usuario=? AND password=?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            // 4. Ejecutar consulta
            ResultSet rs = ps.executeQuery();

            // 5. Validar usuario
            if (rs.next()) {
                // Crear sesión
                HttpSession session = request.getSession();
                session.setAttribute("usuario", usuario);

                // Redirigir al panel
                response.sendRedirect("panel.jsp");
            } else {
                // Usuario incorrecto
                response.sendRedirect("index.html");
            }

            // 6. Cerrar recursos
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