/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Estudiante {
    // creamos los atributos del objeto 
    String nombre;
    String apellido;
    String curso;
    double calificacion;
    
    // metodo: no devuelve, (void), recibe nada
    public void mostrarInfo() {
        // le asignamos un valor a cada atributo creado 
        System.out.print("Nombre: " + nombre);
        System.out.print("Apellido: " + apellido);
        System.out.print("Curso: " + curso);
        System.out.print("Calificacion: " + calificacion);
    }
    
    // acciones que hace el objeto 
    public void subirCalificacion(double puntos) {
        calificacion += puntos;
    }
    
    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
    }
    
    
}
