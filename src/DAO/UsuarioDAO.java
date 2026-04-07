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
}
