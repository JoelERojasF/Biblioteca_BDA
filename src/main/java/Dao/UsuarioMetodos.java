/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import Negocio.Conexion;
import Negocio.IConexion;
import Negocio.Usuario;
import java.util.List;

/**
 *
 * @author le0jx
 */
public class UsuarioMetodos {
        //contraseña de itson "ITSON"
    IConexion conexionBD = new Conexion("root", "ITSON", "jdbc:mysql://localhost/BIBLIOTECA"); 
    
    public void agregarUsuario(String nombre, String correo, String telefono){
    Usuario usuario = new Usuario();
    usuario.setNombre(nombre);
    usuario.setCorreo(correo);
    usuario.setTelefono(telefono);
    
    UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);
    
    usuarioDAO.agregar(usuario);
    }
    
    public void actualizarUsuario(long id ,String nombre, String correo, String telefono){
    Usuario usuario = new Usuario();
    usuario.setId(id);
    usuario.setNombre(nombre);
    usuario.setCorreo(correo);
    usuario.setTelefono(telefono);
    
    UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);
    
    usuarioDAO.actualizar(usuario);
    }
    
    public void eliminarUsuario(long id){
    UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);
    
    usuarioDAO.eliminar(id);
    }
    
    public Usuario consultarUsuario(long id){
        UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);
        return usuarioDAO.consultar(id); 
    }
    
    public List<Usuario> consultarTodosUsuarios(){
        UsuarioDAO usuarioDAO = new UsuarioDAO(conexionBD);
        return usuarioDAO.consultarTodos(); 
    }
}
