/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Autor;
import Negocio.IConexion;
import Negocio.Libro;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class LibroDAO implements IobjetosDAO<Libro> {
    public IConexion conexion;

    public LibroDAO(IConexion conexion) {
        this.conexion = conexion;
    }
    

    @Override
    public boolean agregar(Libro libro) {
        String sentenciaSQL
                = "INSERT INTO Libro(titulo, isbn, anio, existencia, id_autor) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement comandoSQL
                = conexion.crearConexion().prepareStatement(sentenciaSQL)) {

            comandoSQL.setString(1, libro.getTitulo());
            comandoSQL.setString(2, libro.getIsbn());
            comandoSQL.setString(3, libro.getAnio());
            comandoSQL.setInt(4, libro.getExistencia());
            comandoSQL.setLong(5, libro.getAutor().getId());

            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public boolean actualizar(Libro libro) {
        String sentenciaSQL
                = "UPDATE Libro SET titulo = ?, isbn = ?, anio = ?, "
                + "existencias = ?, id_autor = ? WHERE id_libro = ?";

        try (PreparedStatement comandoSQL
                = conexion.crearConexion().prepareStatement(sentenciaSQL)) {

            comandoSQL.setString(1, libro.getTitulo());
            comandoSQL.setString(2, libro.getIsbn());
            comandoSQL.setString(3, libro.getAnio());
            comandoSQL.setInt(4, libro.getExistencia());
            comandoSQL.setLong(5, libro.getAutor().getId());
            comandoSQL.setLong(6, libro.getId());

            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public boolean eliminar(Long id) {
        String sentenciaSQL = "DELETE FROM Libro WHERE id_libro = ?";

        try (PreparedStatement comandoSQL
                = conexion.crearConexion().prepareStatement(sentenciaSQL)) {

            comandoSQL.setLong(1, id);
            return comandoSQL.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public Libro consultar(Long id) {
        String sentenciaSQL
                = "SELECT l.*, a.nombre, a.correo, a.telefono "
                + "FROM Libro l "
                + "JOIN Autor a ON l.id_autor = a.id_autor "
                + "WHERE l.id_libro = ?";

        try (PreparedStatement comandoSQL
                = conexion.crearConexion().prepareStatement(sentenciaSQL)) {

            comandoSQL.setLong(1, id);
            ResultSet rs = comandoSQL.executeQuery();

            if (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getLong("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setCorreo(rs.getString("correo"));
                autor.setTelefono(rs.getString("telefono"));

                Libro libro = new Libro();
                libro.setId(rs.getLong("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setAnio(rs.getString("anio"));
                libro.setExistencia(rs.getInt("existencia"));
                libro.setAutor(autor);

                return libro;
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    @Override
    public List<Libro> consultarTodos() {
        List<Libro> lista = new ArrayList<>();

        String sentenciaSQL
                = "SELECT l.*, a.nombre, a.correo, a.telefono "
                + "FROM Libro l "
                + "JOIN Autor a ON l.id_autor = a.id_autor";

        try (PreparedStatement comandoSQL
                = conexion.crearConexion().prepareStatement(sentenciaSQL); ResultSet rs = comandoSQL.executeQuery()) {

            while (rs.next()) {

                Autor autor = new Autor();
                autor.setId(rs.getLong("id_autor"));
                autor.setNombre(rs.getString("nombre"));
                autor.setCorreo(rs.getString("correo"));
                autor.setTelefono(rs.getString("telefono"));

                Libro libro = new Libro(); 
                libro.setId(rs.getLong("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setIsbn(rs.getString("isbn"));
                libro.setAnio(rs.getString("anio"));
                libro.setExistencia(rs.getInt("existencia"));
                libro.setAutor(autor);

                lista.add(libro);
            }

        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }

        return lista;
    }
    
}
