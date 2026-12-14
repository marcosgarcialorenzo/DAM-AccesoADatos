package RA2.simulacro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionHospital {

    // Cambia "bdhospitales" por el nombre real de tu base de datos si es distinto
    private static final String URL = "jdbc:mysql://localhost:3306/mi_base_datos";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }

    public static void close(Connection conn) {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}