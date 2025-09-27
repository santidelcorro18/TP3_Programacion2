/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
import java.time.LocalDate;

public class Libro {
    
    // creamos los atributos privados del objeto libro 
    private String titulo;
    private String autor;
    private int anioPublicacion;
    
    // usamos anioPublicacion para poder validar el año al crear el objeto 
    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor; 
        setAnioPublicacion(anioPublicacion); 
        
    }
    
    public String getTitulo() { 
        return titulo;
    }
    
    public String getAutor() {
        return autor; 
    }
    
    public void setAnioPublicacion(int anioPublicacion) {
        int actual = LocalDate.now().getYear();
        if (anioPublicacion > 1450 && anioPublicacion <= actual) {
            this.anioPublicacion = anioPublicacion; 
        } else {
            System.out.println("Anio invalido (" + anioPublicacion + "). No se actualizo. Debe estar entre 1451 y " + actual + ".");
        }
        
    }
    
    // mostramos la informacion del libro por pantalla 
    public void mostrarInfo() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor); 
        System.out.println("Anio de publicacion: " + anioPublicacion);
        System.out.println("_________________________");
    }
    
            
    public String toStirng() {
        return titulo + " - " + autor + " - " + anioPublicacion;
    }              
            
}
