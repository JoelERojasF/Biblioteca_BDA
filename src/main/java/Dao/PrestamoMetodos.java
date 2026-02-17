/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Conexion;
import Negocio.IConexion;
import Negocio.Libro;
import Negocio.Prestamo;
import Negocio.Usuario;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class PrestamoMetodos {
     //contraseña de itson "ITSON"
    IConexion conexionBD = new Conexion("root", "ITSON", "jdbc:mysql://localhost/BIBLIOTECA"); 
    
    public void agregarPrestamo(LocalDate fechaPrestamo, LocalDate fechaDevolucion, String estado, Usuario usuario, Libro libr){
        Prestamo prestamo = new Prestamo();
        prestamo.setFechaPrestamo(fechaPrestamo);
        prestamo.setFechaDevolucion(fechaDevolucion);
        prestamo.setEstado(estado);
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libr);
        
        PrestamoDAO prestamosDao = new PrestamoDAO(conexionBD);
        prestamosDao.agregar(prestamo);
    }
    
    public void actualizarPrestamo(long id, LocalDate fechaPrestamo, LocalDate fechaDevolucion, String estado, Usuario usuario, Libro libr){
        Prestamo prestamo = new Prestamo();
        prestamo.setId(id);
        prestamo.setFechaPrestamo(fechaPrestamo);
        prestamo.setFechaDevolucion(fechaDevolucion);
        prestamo.setEstado(estado);
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libr);
        
        PrestamoDAO prestamosDao = new PrestamoDAO(conexionBD);
        prestamosDao.actualizar(prestamo);
    }
    
    public void eliminarPrestamo(long id){
        PrestamoDAO prestamosDao = new PrestamoDAO(conexionBD);
        prestamosDao.eliminar(id);
    }
    
    public Prestamo consultarPrestamo(long id){
        PrestamoDAO prestamosDao = new PrestamoDAO(conexionBD);
        
        return prestamosDao.consultar(id);
    }
    
    public List<Prestamo> consultarTodosPrestamos(){
        PrestamoDAO prestamosDao = new PrestamoDAO(conexionBD);

        return prestamosDao.consultarTodos();
    }
}
