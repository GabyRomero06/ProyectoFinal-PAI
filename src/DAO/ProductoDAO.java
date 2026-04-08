/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author gabri
 */

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Modelo.Producto;
import javax.swing.JOptionPane;

public class ProductoDAO {
    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // Metodo para Insertar Producto
   public int agregar(Producto p) {
        // 1. Consulta para insertar el producto
        String sqlProd = "INSERT INTO producto (nombre, precio, categoria,stock) VALUES (?,?,?,?)";
        // 2. Consulta para crear su espacio en inventario
        String sqlInv = "INSERT INTO inventario (id_producto, cantidad_actual) VALUES (?,?)";

        try {
            con = conectar.getConnection();
            // Usamos RETURN_GENERATED_KEYS para obtener el ID que asigne la DB
            ps = con.prepareStatement(sqlProd, java.sql.Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getStock());
            ps.executeUpdate();

            // Recuperamos el ID generado
            rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int idRecienCreado = rs.getInt(1);

                // Insertamos en la tabla inventario automáticamente
                ps = con.prepareStatement(sqlInv);
                ps.setInt(1, idRecienCreado);
                ps.setInt(2, p.getStock()); // Empieza en 0 o puedes usar p.getCantidad()
                //ps.setInt(3, 5);  Un stock mínimo estándar
                ps.executeUpdate();
            }

            // Cierre manual de recursos
            rs.close();
            ps.close();
            con.close();
            return 1;

        } catch (SQLException e) {
            System.out.println("Error al agregar con inventario: " + e.getMessage());
            return 0;
        }
    }

    // Metodo para Listar Productos
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Producto p = new Producto();
                p.setId_producto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getInt("precio")); // rs.getInt para coincidir con tu modelo
                p.setCategoria(rs.getString("categoria"));
                p.setStock(rs.getInt("stock"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }
    
    public boolean eliminar(int id) {
    String sql = "DELETE FROM producto WHERE id_producto = ?";
    boolean success = false;
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        if (ps.executeUpdate() > 0) success = true;
    } catch (SQLException e) {
        System.out.println("Error al eliminar producto: " + e.getMessage());
    }
    return success;
}
    
    public boolean actualizar(Producto p) {
    String sql = "UPDATE producto SET nombre=?, precio=?, categoria=?, stock=? WHERE id_producto=?";
    boolean success = false;
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, p.getNombre());
        ps.setDouble(2, p.getPrecio());
        ps.setString(3, p.getCategoria());
        ps.setInt(4, p.getStock());
        ps.setInt(5, p.getId_producto());
        if (ps.executeUpdate() > 0) success = true;
    } catch (SQLException e) {
        System.out.println("Error al actualizar producto: " + e.getMessage());
    }
    return success;
}
    
    public Producto buscarPorNombre(String nombre) {
    Producto p = new Producto();
    String sql = "SELECT * FROM producto WHERE nombre = ?";
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, nombre);
        rs = ps.executeQuery();
        if (rs.next()) {
            p.setId_producto(rs.getInt("id_producto"));
            p.setNombre(rs.getString("nombre"));
            // p.setStock(rs.getInt("stock")); // Asegúrate de tener este campo en tu DB
        }
    } catch (SQLException e) {
        System.out.println(e.toString());
    }
    return p;
}
    
    public int obtenerCantidadPorNombre(String nombre) {

        int stock = 0;
        // Consulta que une la tabla productos con inventario
        String sql = "SELECT i.cantidad_actual FROM inventario i "
                + "JOIN producto p ON i.id_producto = p.id_producto "
                + "WHERE p.nombre = ?";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            rs = ps.executeQuery();

            if (rs.next()) {
                stock = rs.getInt("cantidad_actual");
            }

            // Cerramos manualmente antes de salir
            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Error al obtener stock: " + e.getMessage());
        }
        return stock;
    }
    
}