package dao;
import conexiones.ConectorMYSQL;
import modelos.Usuario;
import  java.sql.*;

public class UsuarioDAO {
    private ConectorMYSQL mysql = new ConectorMYSQL();
    public Usuario login(String usuario, String contrasena)
            throws SQLException {
        String sql = "SELECT id, usuario, perfil, estudiante_id " +
                "FROM usuarios WHERE usuario=? AND contrasena=?";
        try (Connection c = mysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, contrasena);
            try (ResultSet r = ps.executeQuery()) {
                if (r.next()) {
                    return new Usuario(r.getInt("id"),
                            r.getInt("estudiante_id"), r.getString("usuario"),
                            r.getString("perfil"));
                }
            }
        }
        return null;
    }
}