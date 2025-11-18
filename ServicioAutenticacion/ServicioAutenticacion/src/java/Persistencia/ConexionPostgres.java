package Persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionPostgres {
    private static final String URL = "jdbc:postgresql://localhost:5432/Prueba2";
    private static final String USER = "postgres";
    private static final String PASSWORD = "salchipapa123";
    private static Connection conexion = null;

    public static Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed()) {
            try {
                Class.forName("org.postgresql.Driver");
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            } catch (ClassNotFoundException e) {
                throw new SQLException("Error: No se encontró el driver de PostgreSQL", e);
            }
        }
        return conexion;
    }
}
