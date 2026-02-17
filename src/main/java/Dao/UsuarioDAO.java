/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.IConexion;
import Negocio.Usuario;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class UsuarioDAO implements IobjetosDAO<Usuario>{
    public IConexion conexion;

    public UsuarioDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public boolean agregar(Usuario usuario) {
 String sentenciaSQL = "INSERT INTO Usuario(nombre, correo, telefono) VALUES (?, ?, ?)";
        try{
             PreparedStatement comandoSQL = conexion.crearConexion().prepareStatement(sentenciaSQL);
             
            comandoSQL.setString(1, usuario.getNombre());
            comandoSQL.setString(2, usuario.getCorreo());
            comandoSQL.setString(3, usuario.getTelefono());
            
            return comandoSQL.executeUpdate() > 0;

        }
        catch(SQLException e){
            System.out.println(e);
            return false;
        }    }

    @Override
    public boolean actualizar(Usuario usuario) {
        String sentenciaSQL
                = "UPDATE Usuario SET nombre = ?, correo = ?, telefono = ? WHERE id_autor = ?";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL)) {

            comandoSQL.setString(1, usuario.getNombre());
            comandoSQL.setString(2, usuario.getCorreo());
            comandoSQL.setString(3, usuario.getTelefono());
            comandoSQL.setLong(4, usuario.getId());

            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public boolean eliminar(Long id) {
        String sentenciaSQL = "DELETE FROM Usuario WHERE id_usuario = ?";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL)) {

            comandoSQL.setLong(1, id);
            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public Usuario consultar(Long id) {
        String sentenciaSQL = "SELECT * FROM Usuario WHERE id_autor = ?";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL)) {

            comandoSQL.setLong(1, id);
            ResultSet rs = comandoSQL.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getLong("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setTelefono(rs.getString("telefono"));
                return usuario;
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    @Override
    public List<Usuario> consultarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sentenciaSQL = "SELECT * FROM Usuario";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL); ResultSet rs = comandoSQL.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getLong("id_usuario"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setTelefono(rs.getString("telefono"));
                lista.add(usuario);
            }

        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }

        return lista;
    }
    
}
