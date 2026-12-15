package dao;

import conexiones.ConectorMYSQL;
import modelos.Estudiante;

import java.sql.*;


public class EstudianteDAO {
    private ConectorMYSQL mysql = new ConectorMYSQL();

    public void consultarEstudiantes() {
        String sql = "SELECT * FROM estudiantes";

        // El try-with-resources abre y cierra automáticamente la conexión, la sentencia y el resultado
        try {
            Connection conexion = mysql.conectar();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);

            while (resultado.next()) {
                System.out.println(
                        resultado.getInt("id") + " | " +
                                resultado.getString("nombre") + " " +
                                resultado.getString("apellido") + " | " +
                                resultado.getString("carrera") + " | Edad: " +
                                resultado.getInt("edad") + " | Promedio: " +
                                resultado.getDouble("promedio")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar los estudiantes:");
            System.out.println(e.getMessage());
        }
    }

    public void insertarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, apellido, carrera, edad, promedio) VALUES\n" +
                "(?,?,?,?,?)";

        try {
            Connection conexion = mysql.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            sentencia.setString(1, estudiante.getNombre());
            sentencia.setString(2, estudiante.getApellido());
            sentencia.setString(3, estudiante.getCarrera());
            sentencia.setInt(4, estudiante.getEdad());
            sentencia.setDouble(5, estudiante.getPromedio());
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Estudiante insertado correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar datos de estudiantes:");
            System.out.println(e.getMessage());
        }
    }
}
