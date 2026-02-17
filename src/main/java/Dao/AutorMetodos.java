/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Autor;
import Negocio.Conexion;
import Negocio.IConexion;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class AutorMetodos {
    //contraseña de itson "ITSON"
    IConexion conexionBD = new Conexion("root", "ITSON", "jdbc:mysql://localhost/BIBLIOTECA"); 
    
    public void agregarAutor(String nombre, String correo, String telefono){
    Autor autor = new Autor();
    autor.setNombre(nombre);
    autor.setCorreo(correo);
    autor.setTelefono(telefono);
    
    AutorDAO autorDao = new AutorDAO(conexionBD);
    
    autorDao.agregar(autor);
    }
    
    public void actualizarAutor(long id ,String nombre, String correo, String telefono){
    Autor autor = new Autor();
    autor.setId(id);
    autor.setNombre(nombre);
    autor.setCorreo(correo);
    autor.setTelefono(telefono);
    
    AutorDAO autorDao = new AutorDAO(conexionBD);
    
    autorDao.actualizar(autor);
    }
    
    public void eliminarAutor(long id){
    AutorDAO autorDao = new AutorDAO(conexionBD);
    
    autorDao.eliminar(id);
    }
    
    public Autor consultarAutor(long id){
        AutorDAO autorDao = new AutorDAO(conexionBD);
        return autorDao.consultar(id); 
    }
    
    public List<Autor> consultarTodosAutores(){
        AutorDAO autorDao = new AutorDAO(conexionBD);
        return autorDao.consultarTodos(); 
    }
}
