package conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectorMYSQL {
    // 1. Se agregaron los dos puntos (:) y se corrigió el puerto a 3306
    private String url = "jdbc:mysql://localhost:3306/instituto";
    private String usuario = "root";
    private String contrasena = "Joseph%EM3";

    public Connection conectar() throws java.sql.SQLException {
        Connection conexion; // variable de tipo Connection
        conexion = DriverManager.getConnection(url, usuario, contrasena);
        return conexion;
    }
}
