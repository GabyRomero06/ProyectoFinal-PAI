/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;
  import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author gabri
 */
public class Conexion {
    
    private Connection con;
    // Ajusta el nombre de tu base de datos, usuario y contraseña
    private final String url = "jdbc:mysql://localhost:3306/proyectofinal"; 
    private final String user = "root"; 
    private final String pass = ""; // Tu contraseña de MySQL

    public Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }
}
    
