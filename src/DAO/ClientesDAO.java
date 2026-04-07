/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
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
import Modelo.Cliente;
import javax.swing.JOptionPane;

public class ClientesDAO {
    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // 1. Metodo para INSERTAR (Create)
    public int agregar(Cliente c) {
        String sql = "INSERT INTO Clientes (nombre, correo, telefono) VALUES (?,?,?)";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCorreo());
            ps.setString(3, c.getTelefono());
            return ps.executeUpdate(); 
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
            return 0;
        }
    }

    // 2. Metodo para LISTAR (Read)
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId_cliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    // 3. Metodo para ELIMINAR (Delete)
    public void eliminar(int id) {
        String sql = "DELETE FROM Clientes WHERE id_cliente = " + id;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
    public boolean actualizar(Cliente cl) {
        String sql = "UPDATE clientes SET  nombre=?, correo=?, telefono=? WHERE id_cliente=?";
        boolean success = false; // Variable para rastrear el resultado

        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, cl.getNombre());
            ps.setString(2, cl.getCorreo());
            ps.setString(3, cl.getTelefono());
            ps.setInt(4, cl.getId_cliente());

            // executeUpdate devuelve el número de filas afectadas
            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                success = true; 
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            success = false;
        }

        return success; 
    }
  
}

