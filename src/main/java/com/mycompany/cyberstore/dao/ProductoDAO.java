package com.mycompany.cyberstore.dao;

import com.mycompany.cyberstore.model.Producto;
import java.sql.*;
import java.util.*;

public class ProductoDAO {

    // 🔹 Datos de conexión (usa tu misma BD)
    private String url = "jdbc:mysql://localhost:3306/servletlogin";
    private String user = "root";
    private String pass = "";

    // 🔹 Método para conectar a la BD
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, pass);
    }

    // ✅ LISTAR PRODUCTOS
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM productos");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Producto p = new Producto();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    // ✅ AGREGAR PRODUCTO
    public void agregar(Producto p) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO productos(nombre, precio) VALUES (?, ?)")) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ ELIMINAR PRODUCTO
    public void eliminar(int id) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "DELETE FROM productos WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}