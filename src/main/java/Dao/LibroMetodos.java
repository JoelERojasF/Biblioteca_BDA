/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Autor;
import Negocio.Conexion;
import Negocio.IConexion;
import Negocio.Libro;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class LibroMetodos {
    //contraseña de itson "ITSON"
    IConexion conexionBD = new Conexion("root", "ITSON", "jdbc:mysql://localhost/BIBLIOTECA"); 
    
    public void agregarLibro(String titulo, String isbn, String anio, int existencias, Autor autor){
    Libro libro = new Libro();
    libro.setTitulo(titulo);
    libro.setIsbn(isbn);
    libro.setAnio(anio);
    libro.setExistencia(existencias);
    libro.setAutor(autor);
    
    LibroDAO  libroDao = new LibroDAO(conexionBD);
    libroDao.agregar(libro);
    }
    
    public void actualizarLibro(long id, String titulo, String isbn, String anio, int existencia, Autor autor){
        Libro libro = new Libro();
        libro.setId(id);
        libro.setTitulo(titulo);
        libro.setIsbn(isbn);
        libro.setAnio(anio);
        libro.setExistencia(existencia);
        libro.setAutor(autor);

        LibroDAO libroDao = new LibroDAO(conexionBD);
        libroDao.actualizar(libro);
    }
    
    public void eliminarLibro(long id){
        LibroDAO libroDao = new LibroDAO(conexionBD);
        libroDao.eliminar(id);
    }
    
    public Libro consultarLibro(long id){
        LibroDAO libroDao = new LibroDAO(conexionBD);
        return libroDao.consultar(id);
    }
    
    public List<Libro> consultarTodosLibros(){
        LibroDAO libroDao = new LibroDAO(conexionBD);
        return libroDao.consultarTodos();
    }
    
}
