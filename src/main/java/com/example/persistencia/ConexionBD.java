package com.example.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    private static final String USUARIO = "system";
    private static final String CONTRASENA = "oracle123";
    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";

    private static ConexionBD instancia;
    private Connection conexion;

    private ConexionBD() {
    }

    public static ConexionBD getInstance() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public Connection getConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
                System.out.println("✓ Conexión a Oracle exitosa");
            }
            return conexion;
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Driver de Oracle no encontrado: " + e.getMessage());
            throw new SQLException("Error al cargar el driver de Oracle", e);
        } catch (SQLException e) {
            System.err.println("✗ Error de conexión a Oracle: " + e.getMessage());
            throw e;
        }
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("✓ Conexión cerrada");
            }
        } catch (SQLException e) {
            System.err.println("✗ Error al cerrar conexión: " + e.getMessage());
        }
    }
}
