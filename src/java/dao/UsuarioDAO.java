package dao;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Usuario;

public class UsuarioDAO {

    // INSERT
    public boolean registrarUsuario(Usuario u) {
        boolean respuesta = false;

        try {
            Connection con = Conexion.getConexion();
            String sql = "INSERT INTO usuario(nombre, correo, contraseña) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getContraseña());

            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                respuesta = true;
            }

        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e);
        }

        return respuesta;
    }

    // SELECT
    public List<Usuario> listarUsuarios() {

        List<Usuario> lista = new ArrayList<>();

        try {
            Connection con = Conexion.getConexion();
            String sql = "SELECT * FROM usuario";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();

                u.setId_usuario(rs.getInt("id_usuario"));
                u.setNombre(rs.getString("nombre"));
                u.setCorreo(rs.getString("correo"));
                u.setContraseña(rs.getString("contraseña"));

                lista.add(u);
            }

        } catch (Exception e) {
            System.out.println("Error al listar usuarios: " + e);
        }

        return lista;
    }

    // DELETE
    public boolean eliminarUsuario(int id) {
        boolean respuesta = false;

        try {
            Connection con = Conexion.getConexion();
            String sql = "DELETE FROM usuario WHERE id_usuario=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                respuesta = true;
            }

        } catch (Exception e) {
            System.out.println("Error al eliminar usuario: " + e);
        }

        return respuesta;
    }

    // UPDATE
    public boolean actualizarUsuario(Usuario u) {
        boolean respuesta = false;

        try {
            Connection con = Conexion.getConexion();
            String sql = "UPDATE usuario SET nombre=?, correo=?, contraseña=? WHERE id_usuario=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, u.getNombre());
            ps.setString(2, u.getCorreo());
            ps.setString(3, u.getContraseña());
            ps.setInt(4, u.getId_usuario());

            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                respuesta = true;
            }

        } catch (Exception e) {
            System.out.println("Error al actualizar usuario: " + e);
        }

        return respuesta;
    }
}