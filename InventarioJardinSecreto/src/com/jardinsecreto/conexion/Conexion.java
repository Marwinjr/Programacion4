// Archivo: src/com/jardinsecreto/conexion/Conexion.java
package com.jardinsecreto.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/jardin_secreto_db";
    private static final String USUARIO = "root"; // Tu usuario de MySQL
    private static final String CONTRASENA = ""; // Tu contraseña de MySQL

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}