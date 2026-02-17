/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Negocio;

/**
 *
 * @author le0jx
 */
public class Libro {
    long id;
    String titulo;
    String isbn;
    String anio;
    int existencia;
    Autor autor;

    public Libro() {
    }

    public Libro(String titulo) {
        this.titulo = titulo;
    }

    public Libro( String titulo, String isbn, String anio, int existencia, Autor autor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anio = anio;
        this.existencia = existencia;
        this.autor = autor;
    }

    public Libro(long id, String titulo, String isbn, String anio, int existencia, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.isbn = isbn;
        this.anio = anio;
        this.existencia = existencia;
        this.autor = autor;
    }

    public long getId() {
        return id;
    }

//    public void setId(long id) {
//        this.id = id;
//    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencias) {
        this.existencia = existencias;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void setId(long id) {
        this.id = id;
    }
    
}
