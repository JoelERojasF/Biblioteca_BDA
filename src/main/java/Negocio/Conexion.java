/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author le0jx
 */
public class Conexion implements IConexion{

    String usuario;
    String contrasenia;
    String cadenaConexion;

    public Conexion(String usuario, String contrasenia, String cadenaConexion) {
        this.usuario = usuario;
        this.contrasenia = contrasenia;
        this.cadenaConexion = cadenaConexion;
    }
    
    @Override
    public Connection crearConexion() {
        try {
            Connection conexion
                    = DriverManager.getConnection(cadenaConexion, usuario, contrasenia);
            return conexion;
        } catch (SQLException e) {
            System.out.println(e);
            return null;
        }    
    }
    
}
