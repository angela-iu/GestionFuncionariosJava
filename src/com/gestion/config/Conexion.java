package com.gestion.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Conexion {
    private static final Properties props = new Properties();

    static {
        try (FileInputStream in = new FileInputStream("config.properties")) {
            props.load(in);
        } catch (IOException e) {
            // Si no encuentra el archivo, lanza un error claro
            System.err.println("ADVERTENCIA: No se encontró config.properties. "
                    + "Asegúrese de crearlo basado en el ejemplo.");
        }
    }

    private Conexion() {}

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.user"),
                props.getProperty("db.password")
            );
        } catch (SQLException e) {
            throw new SQLException("Error de conexión: Verifique sus credenciales en config.properties");
        }
    }
}