package com.mycompany.practicoprogramacionb;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    
    public static Connection conectar() {
        Connection conexion = null;
        // Usamos la IP directa 127.0.0.1 y el puerto estándar 3306
        String url = "jdbc:mysql://127.0.0.1:3306/empresa_db";
        String user = "root";
        String password = ""; // En XAMPP va vacío sin espacios
        
        try {
            // Forzamos la carga manual del driver por si las dudas
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: No se encontró el driver JDBC de MySQL.");
        } catch (SQLException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}