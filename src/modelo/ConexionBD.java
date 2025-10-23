/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Daniel
 */
public class ConexionBD {
    private String URL = "jdbc:postgresql://localhost:5432/votacionesdb";
    private String USER = "postgres";
    private String PASSWORD = "root";

    public Connection conectar() {
        try {
            Class.forName("org.postgresql.Driver");
            
            Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa con la base de datos PostgreSQL");
            return conexion;
        } catch (ClassNotFoundException e) {
            System.out.println("No se encontró el driver JDBC de PostgreSQL: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexión a la base de datos: " + e.getMessage());
        }
        return null;
    }
    
}
