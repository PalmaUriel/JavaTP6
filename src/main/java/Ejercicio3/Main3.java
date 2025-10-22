/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author Uriss
 */
public class Main3 {
    public static void main(String[] args) {
        Universidad utn = new Universidad("UTN - Programacion II");
        
        Profesor pA = new Profesor("P001", "Dr. Alan Turing", "Algoritmos");
        Profesor pB = new Profesor("P002", "Dra. Grace Hopper", "Programacion");
        Profesor pC = new Profesor("P003", "Ing. Linus Torvalds", "Sistemas Operativos");
        
        Curso c1 = new Curso("C101", "POO Avanzada", 6);
        Curso c2 = new Curso("C102", "Estructuras de Datos", 8);
        Curso c3 = new Curso("C103", "Bases de Datos", 5);
        Curso c4 = new Curso("C104", "Redes y Telecom.", 4);
        Curso c5 = new Curso("C105", "Desarrollo Web", 7);

        utn.agregarProfesor(pA); utn.agregarProfesor(pB); utn.agregarProfesor(pC);
        utn.agregarCurso(c1); utn.agregarCurso(c2); utn.agregarCurso(c3); utn.agregarCurso(c4); utn.agregarCurso(c5);

        System.out.println("\n>>> 3. Asignaciones iniciales");
        utn.asignarProfesorACurso("C101", "P002"); 
        utn.asignarProfesorACurso("C102", "P001"); 
        utn.asignarProfesorACurso("C103", "P002"); 
        utn.asignarProfesorACurso("C104", "P003"); 

        utn.listarCursos();
        utn.listarProfesores();

        System.out.println(">>> 5. Cambiar profesor de C101 (POO) de Hopper(P002) a Turing(P001)");
        utn.asignarProfesorACurso("C101", "P001"); 
        utn.listarProfesores(); 

        System.out.println(">>> 6. Remover el curso C102 (Estructuras)");
        utn.eliminarCurso("C102");
        utn.listarProfesores(); 

        System.out.println(">>> 7. Remover el profesor Linus Torvalds (P003)");
        utn.eliminarProfesor("P003");
        utn.listarCursos(); 

        utn.reporteCursosPorProfesor();
    }
}
