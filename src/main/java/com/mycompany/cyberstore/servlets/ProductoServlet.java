package com.mycompany.cyberstore.servlets;

import com.mycompany.cyberstore.dao.ProductoDAO;
import com.mycompany.cyberstore.model.Producto;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import java.io.IOException;
import java.util.List;

@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    // Crear objeto DAO
    ProductoDAO dao = new ProductoDAO();

    // 🔹 MÉTODO GET → LISTAR y ELIMINAR
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener acción (si existe)
        String accion = request.getParameter("accion");

        // 🔸 ELIMINAR
        if ("eliminar".equals(accion)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.eliminar(id);
        }

        // 🔸 LISTAR PRODUCTOS
        List<Producto> lista = dao.listar();

        // Enviar lista a la vista
        request.setAttribute("productos", lista);

        // Redirigir a JSP
        request.getRequestDispatcher("productos.jsp").forward(request, response);
    }

    // 🔹 MÉTODO POST → AGREGAR
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener datos del formulario
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));

        // Crear objeto producto
        Producto p = new Producto();
        p.setNombre(nombre);
        p.setPrecio(precio);

        // Guardar en BD
        dao.agregar(p);

        // Redirigir para actualizar lista
        response.sendRedirect("productos");
    }
}