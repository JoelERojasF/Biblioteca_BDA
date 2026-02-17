    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.IConexion;
import Negocio.Libro;
import Negocio.Prestamo;
import Negocio.Usuario;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class PrestamoDAO implements IobjetosDAO<Prestamo>{
    public IConexion conexion;

    public PrestamoDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public boolean agregar(Prestamo prestamo) {
        String sql =
        "INSERT INTO Prestamo(fecha_prestamo, fecha_devolucion, estado, id_usuario, id_libro) " +
        "VALUES (?, ?, ?, ?, ?)";

    try (PreparedStatement ps =
         conexion.crearConexion().prepareStatement(sql)) {

        ps.setDate(1, Date.valueOf(prestamo.getFechaPrestamo()));
        ps.setDate(2, Date.valueOf(prestamo.getFechaDevolucion()));
        ps.setString(3, prestamo.getEstado());
        ps.setLong(4, prestamo.getUsuario().getId());
        ps.setLong(5, prestamo.getLibro().getId());

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println(e);
        return false;
    }
    }

    @Override
    public boolean actualizar(Prestamo prestamo) {
        String sql
                = "UPDATE Prestamo SET fecha_prestamo = ?, fecha_devolucion = ?, estado = ?, "
                + "id_usuario = ?, id_libro = ? WHERE id_prestamo = ?";

        try (PreparedStatement ps
                = conexion.crearConexion().prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(prestamo.getFechaPrestamo()));
            ps.setDate(2, Date.valueOf(prestamo.getFechaDevolucion()));
            ps.setString(3, prestamo.getEstado());
            ps.setLong(4, prestamo.getUsuario().getId());
            ps.setLong(5, prestamo.getLibro().getId());
            ps.setLong(6, prestamo.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }    }

    @Override
    public boolean eliminar(Long id) {
        String sql = "DELETE FROM Prestamo WHERE id_prestamo = ?";

        try (PreparedStatement ps
                = conexion.crearConexion().prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println(e);
            return false;
        }
    }

    @Override
    public Prestamo consultar(Long id) {
        String sql
                = "SELECT p.*, u.nombre AS nombre_usuario, u.correo, "
                + "l.titulo, l.isbn "
                + "FROM Prestamo p "
                + "JOIN Usuario u ON p.id_usuario = u.id_usuario "
                + "JOIN Libro l ON p.id_libro = l.id_libro "
                + "WHERE p.id_prestamo = ?";

        try (PreparedStatement ps
                = conexion.crearConexion().prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Usuario usuario = new Usuario();
                usuario.setId(rs.getLong("id_usuario"));
                usuario.setNombre(rs.getString("nombre_usuario"));
                usuario.setCorreo(rs.getString("correo"));

                Libro libro = new Libro();
                libro.setId(rs.getLong("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setIsbn(rs.getString("isbn"));

                Prestamo prestamo = new Prestamo();
                prestamo.setId(rs.getLong("id_prestamo"));
                prestamo.setFechaPrestamo(
                        rs.getDate("fecha_prestamo").toLocalDate()
                );
                prestamo.setFechaDevolucion(
                        rs.getDate("fecha_devolucion").toLocalDate()
                );
                prestamo.setEstado(rs.getString("estado"));
                prestamo.setUsuario(usuario);
                prestamo.setLibro(libro);

                return prestamo;
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;    }

    @Override
    public List<Prestamo> consultarTodos() {
        List<Prestamo> lista = new ArrayList<>();

        String sql
                = "SELECT p.*, u.nombre AS nombre_usuario, u.correo, "
                + "l.titulo, l.isbn "
                + "FROM Prestamo p "
                + "JOIN Usuario u ON p.id_usuario = u.id_usuario "
                + "JOIN Libro l ON p.id_libro = l.id_libro";

        try (PreparedStatement ps
                = conexion.crearConexion().prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Usuario usuario = new Usuario();
                usuario.setId(rs.getLong("id_usuario"));
                usuario.setNombre(rs.getString("nombre_usuario"));
                usuario.setCorreo(rs.getString("correo"));

                Libro libro = new Libro();
                libro.setId(rs.getLong("id_libro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setIsbn(rs.getString("isbn"));

                Prestamo prestamo = new Prestamo();
                prestamo.setId(rs.getLong("id_prestamo"));
                prestamo.setFechaPrestamo(
                        rs.getDate("fecha_prestamo").toLocalDate()
                );
                prestamo.setFechaDevolucion(
                        rs.getDate("fecha_devolucion").toLocalDate()
                );
                prestamo.setEstado(rs.getString("estado"));
                prestamo.setUsuario(usuario);
                prestamo.setLibro(libro);

                lista.add(prestamo);
            }

        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }

        return lista;
    }
    
}
