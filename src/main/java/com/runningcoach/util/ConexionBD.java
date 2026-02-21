package com.runningcoach.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/runningcoach";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a la base de datos");
            return con;

        } catch (ClassNotFoundException | SQLException e) {   // 👈 AQUÍ ESTÁ EL CAMBIO
            System.out.println("❌ Error de conexión: " + e.getMessage());
            return null;
        }
    }
}
