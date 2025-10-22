/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author Uriss
 */
public class Libro {
    private String isbn;
    private String titulo; // Atributo que queremos exponer
    private int anioPublicacion;
    private Autor autor;
    
    public Libro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }
    
    public String getIsbn() { return isbn; }
    public int getAnioPublicacion() { return anioPublicacion; }
    
    public String getTitulo() { return titulo; } 
    
    public void mostrarInfo() { 
        System.out.println("Libro [ISBN: " + isbn + ", Titulo: " + titulo + 
                           ", Año: " + anioPublicacion + ", Autor: " + autor.getNombre() + 
                           " (" + autor.getNacionalidad() + ")]");
    }
}
