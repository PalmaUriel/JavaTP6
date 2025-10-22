/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author Uriss
 */
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) { 
    Libro nuevoLibro = new Libro(isbn, titulo, anioPublicacion, autor);
    this.libros.add(nuevoLibro);
    
   
    System.out.println("Libro agregado: " + nuevoLibro.getTitulo()); 
}


    public void listarLibros() {
        System.out.println("\n Libros en " + nombre );
        for (Libro l : libros) { //
            l.mostrarInfo();
        }

    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) { //
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                return l;
            }
        }
        return null;
    }
    
    public boolean eliminarLibro(String isbn) { //
        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro != null) {
            this.libros.remove(libro); 
            System.out.println("Libro eliminado: " + libro.getTitulo());
            return true;
        }
        return false;
    }
    
    public int obtenerCantidadLibros() {
        return this.libros.size(); //
    }
    
    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\nLibros publicados en " + anio); //
        for (Libro l : libros) {
            if (l.getAnioPublicacion() == anio) {
                l.mostrarInfo();
            }
        }

    }
}
