/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio2;

/**
 *
 * @author Uriss
 */
public class Main2 {
    public static void main(String[] args) {
        
        Autor a1 = new Autor("AU001", "Gabriel Garcia Marquez", "Colombiana");
        Autor a2 = new Autor("AU002", "J.K. Rowling", "Britanica");
        
        Biblioteca bibliotecaCentral = new Biblioteca("Biblioteca Municipal");
        
        bibliotecaCentral.agregarLibro("978-0123", "Cien años de soledad", 1967, a1);
        bibliotecaCentral.agregarLibro("978-4567", "El amor en los tiempos del colera", 1985, a1);
        bibliotecaCentral.agregarLibro("978-8901", "Harry Potter y la Piedra Filosofal", 1997, a2);
        
        bibliotecaCentral.listarLibros();
        
        System.out.println("Cantidad total de libros: " + bibliotecaCentral.obtenerCantidadLibros());
        
        bibliotecaCentral.filtrarLibrosPorAnio(1967);
    }
}
