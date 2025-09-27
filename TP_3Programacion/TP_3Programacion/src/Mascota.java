/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Mascota {
    // creamos los atribustos del objeto mascota
    String nombre;
    String tipo;
    int edad;
        
    void mostrarInfo() {
        // mostramos la informacin de la mascota 
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Edad: " + edad + " anios");
        System.out.println("_________________________");
        
    }
    
    // metodo para cumplir años 
    void cumplirAnios() {
        edad++; // sumamos un año
    }
    
    // metodo para cambiar el nombre 
    void cambiarNombre(String nuevoNombre) {
        nombre = nuevoNombre; 
    }
}
    

