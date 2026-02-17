/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Autor;
import Negocio.IConexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class AutorDAO implements IobjetosDAO<Autor>{
    public IConexion conexion;

    public AutorDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public boolean agregar(Autor autor) {
        String sentenciaSQL = "INSERT INTO Autor(nombre, correo, telefono) VALUES (?, ?, ?)";
        try{
             PreparedStatement comandoSQL = conexion.crearConexion().prepareStatement(sentenciaSQL);
             
            comandoSQL.setString(1, autor.getNombre());
            comandoSQL.setString(2, autor.getCorreo());
            comandoSQL.setString(3, autor.getTelefono());
            
            return comandoSQL.executeUpdate() > 0;
             
        }
        catch(SQLException e){
            System.out.println(e);
            return false;
        }
    }

    @Override
    public boolean actualizar(Autor autor) {
        String sentenciaSQL
                = "UPDATE Autor SET nombre = ?, correo = ?, telefono = ? WHERE id_autor = ?";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL)) {

            comandoSQL.setString(1, autor.getNombre());
            comandoSQL.setString(2, autor.getCorreo());
            comandoSQL.setString(3, autor.getTelefono());
            comandoSQL.setLong(4, autor.getId());

            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public boolean eliminar(Long id) {
        String sentenciaSQL = "DELETE FROM Autor WHERE id_autor = ?";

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
    public Autor consultar(Long id) {
        String sentenciaSQL = "SELECT * FROM Autor WHERE id_autor = ?";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL)) {

            comandoSQL.setLong(1, id);
            ResultSet rs = comandoSQL.executeQuery();

            if (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getLong("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setCorreo(rs.getString("correo"));
                autor.setTelefono(rs.getString("telefono"));
                return autor;
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    @Override
    public List<Autor> consultarTodos() {
        List<Autor> lista = new ArrayList<>();
        String sentenciaSQL = "SELECT * FROM Autor";

        try (PreparedStatement comandoSQL = conexion.crearConexion()
                .prepareStatement(sentenciaSQL); ResultSet rs = comandoSQL.executeQuery()) {

            while (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getLong("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setCorreo(rs.getString("correo"));
                autor.setTelefono(rs.getString("telefono"));
                lista.add(autor);
            }

        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }

        return lista;
    }
    
    
}
