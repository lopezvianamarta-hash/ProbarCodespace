package src.presenter;

import src.model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioPresenter {
    private String url = "jdbc:oracle:thin:@//host:puerto/servicio"; // Cambia host, puerto y servicio
    private String usuario = "usuario"; // Cambia por tu usuario
    private String contrasena = "contrasena"; // Cambia por tu contraseña

    public List<Usuario> obtenerUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT id, nombre, email FROM usuarios");
            while (rs.next()) {
                usuarios.add(new Usuario(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email")
                ));
            }
            rs.close();
            stmt.close();
            conexion.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return usuarios;
    }
}
