/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author le0jx
 */
public class validadores {
    public boolean validarNumero(String id){
        if(id == null || id.trim().isEmpty()) return false;
        String patron = "^[1-9]\\d*$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(id.trim());
        return matcher.matches();
    }
    
    public boolean validarTelefono(String telefono) {
        // Acepta exactamente 10 dígitos (ejemplo: 6621234567)
        if(telefono == null || telefono.trim().isEmpty()) return false;
        String patron = "^\\d{10}$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(telefono.trim());
        return matcher.matches();
    }


    public boolean validarEmail(String Email){
        // Usuario: letras, números, punto, guion bajo (1-20)
        // Dominio: letras, números, punto, guion bajo (1-20)
        // Extensión: punto seguido de 1 o 3 letras
        if(Email == null || Email.trim().isEmpty()) return false;
        String patron = "^(?!.*\\.\\.)[A-Za-z0-9._]{1,20}@[A-Za-z0-9._]{1,20}\\.[A-Za-z]{1,3}$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(Email.trim());
        return matcher.matches();
    }
    
    public boolean validarNombre(String nombre){
        // Patrón: ^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{1,50}$
        // ^ inicio
        // [A-Za-zÁÉÍÓÚáéíóúÑñ ] letras mayúsculas/minúsculas, acentos, ñ, espacios
        // {1,50} entre 1 y 50 caracteres
        // $ fin
        if(nombre == null || nombre.trim().isEmpty()) return false;
        String patron = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{1,50}$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(nombre);
        return matcher.matches();
    }
    
    public boolean validarISBN(String isbn){
        if(isbn == null || isbn.trim().isEmpty()) return false;
        String patron = "^(?:ISBN(?:-1[03])?:?\\s*)?(?=[0-9X]{10}$|(?=(?:[0-9]+[-\\s]){3})[-\\s0-9X]{13}$|(?=[0-9]{13}$)|(?=(?:[0-9]+[-\\s]){4})[-\\s0-9]{17}$)(?:97[89][-\\s]?)?[0-9]{1,5}[-\\s]?[0-9]+[-\\s]?[0-9]+[-\\s]?[0-9X]$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(isbn.trim());
        return matcher.matches();
    }
    
    public boolean validarAnio(String anio){
        if(anio == null || anio.trim().isEmpty()) return false;
        String patron = "^\\d{4}$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(anio.trim());
        return matcher.matches();
    }
    
    public boolean validarFecha(String fecha){
        if(fecha == null || fecha.trim().isEmpty()) return false;
        String patron = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$";
        Pattern p = Pattern.compile(patron);
        Matcher matcher = p.matcher(fecha.trim());
        return matcher.matches();
    }
}
