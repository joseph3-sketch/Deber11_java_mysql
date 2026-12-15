package dao;

import conexiones.ConectorMYSQL;
import modelos.Asignatura;

import java.sql.*;

public class AsignaturasDAO {
    private ConectorMYSQL mysql = new ConectorMYSQL();

    public void consultarAsignaturas() {
        String sql = "SELECT * FROM asignaturas";

        try {
            Connection conexion = mysql.conectar();
            Statement sentencia = conexion.createStatement();
            ResultSet resultado = sentencia.executeQuery(sql);

            while (resultado.next()) {
                System.out.println(
                        resultado.getInt("id") + " | " +
                                resultado.getString("codigo") + " | " +
                                resultado.getString("nombre") + " | " +
                                resultado.getInt("creditos") + " | " +
                                resultado.getInt("horas")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar las asignaturas:");
            System.out.println(e.getMessage());
        }
    }


    public void insertarAsignatura(Asignatura asignatura) {
        String sql = "INSERT INTO asignaturas (codigo, nombre, creditos, horas) VALUES\n" +
                "(?,?,?,?)";

        try {
            Connection conexion = mysql.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            sentencia.setString(1, asignatura.getCodigo());
            sentencia.setString(2, asignatura.getNombre());
            sentencia.setInt(3, asignatura.getCreditos());
            sentencia.setInt(4, asignatura.getHoras());
            int filasAfectadas = sentencia.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Asignatura insertado correctamente.");
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar datos de Asiganatura:");
            System.out.println(e.getMessage());
        }
    }



}
