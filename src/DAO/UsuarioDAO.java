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
import Modelo.Usuario;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioDAO {
    Conexion conectar = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // Metodo fundamental para el Login
    public Usuario login(String nombre, String contrasena) {
        Usuario us = new Usuario();
        String sql = "SELECT * FROM usuario WHERE nombre_usuario = ? AND contrasena = ?";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, contrasena);
            rs = ps.executeQuery();
            
            if (rs.next()) {
                us.setId_usuario(rs.getInt("id_usuario"));
                us.setNombre_usuario(rs.getString("nombre_usuario"));
                us.setContrasena(rs.getString("contrasena"));
                us.setFuncion(rs.getString("funcion"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error en login: " + e.getMessage());
        }
        return us;
    }
    
    public boolean agregarUsuario(String user, String contrasena, String funcion) {
        String sql = "INSERT INTO usuario (nombre_usuario, contrasena, funcion) VALUES (?,?,?)";
        boolean success = false;
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, user);
            ps.setString(2, contrasena);
            ps.setString(3, funcion);

            if (ps.executeUpdate() > 0) {
                success = true;
            }
        } catch (SQLException e) {
            System.out.println("Error al crear usuario: " + e.getMessage());
        }
        return success;
    }
    
    public List<Object[]> listarUsuario() {
    List<Object[]> lista = new ArrayList<>();
    String sql = "SELECT id_usuario, nombre_usuario, funcion FROM usuario";
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        rs = ps.executeQuery();
        while (rs.next()) {
            Object[] fila = new Object[3];
            fila[0] = rs.getInt("id_usuario");
            fila[1] = rs.getString("nombre_usuario");
            fila[2] = rs.getString("funcion");
            lista.add(fila);
        }
        // Cierre manual de recursos
        rs.close(); ps.close(); con.close();
    } catch (SQLException e) {
        System.out.println("Error al listar usuarios: " + e.getMessage());
    }
    return lista;
}
    
    // MÉTODO MODIFICAR
public boolean modificarUsuario(int id, String user, String contrasena, String funcion) {
    String sql = "UPDATE usuarios SET nombre_usuario=?, contrasena=?, funcion=? WHERE id_usuario=?";
    boolean success = false;
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, user);
        ps.setString(2, contrasena);
        ps.setString(3, funcion);
        ps.setInt(4, id);
        
        if (ps.executeUpdate() > 0) {
            success = true;
        }
    } catch (SQLException e) {
        System.out.println("Error al modificar usuario: " + e.getMessage());
    }
    return success;
}

// MÉTODO ELIMINAR
public boolean eliminarUsuario(int id) {
    String sql = "DELETE FROM usuario WHERE id_usuario=?";
    boolean success = false;
    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        
        if (ps.executeUpdate() > 0) {
            success = true;
        }
    } catch (SQLException e) {
        System.out.println("Error al eliminar usuario: " + e.getMessage());
    }
    return success;
}

public String obtenerRol(String usuario) {
        String rol = "";
        String sql = "SELECT funcion FROM usuario WHERE nombre_usuario = ?";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            rs = ps.executeQuery();
            if (rs.next()) {
                rol = rs.getString("funcion");
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener rol: " + e.getMessage());
        }
        return rol;
    }
}
