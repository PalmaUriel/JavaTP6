/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ejercicio3;

/**
 *
 * @author Uriss
 */
import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private List<Curso> cursos; 

    public Profesor(String id, String nombre, String departamento) {
        this.id = id;
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public List<Curso> getCursos() { return cursos; }

    public void desvincularTodosLosCursos() {
        for (Curso c : new ArrayList<>(cursos)) {
             c.setProfesor(null); 
        }
        this.cursos.clear();
    }

    public void mostrarInfo() {
        String listaCursos = "";
        for (Curso c : cursos) {
            listaCursos += c.getCodigo() + ", ";
        }
        if (!cursos.isEmpty()) {
            listaCursos = listaCursos.substring(0, listaCursos.length() - 2);
        }
        System.out.println("Profesor [ID: " + id + ", Nombre: " + nombre + ", Cursos: " + cursos.size() + 
                           ((cursos.isEmpty() ? "" : " (" + listaCursos + ")")) + "]");
    }
}
