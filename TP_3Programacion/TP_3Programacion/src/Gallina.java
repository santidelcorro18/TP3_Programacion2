/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Gallina {
    
    // Creamos los atributos 
    private int idGallina; 
    private int edad;
    private int huevosPuestos;
    
    // Usamos un constructor para inicializar la gallina con id y edad inicial 
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    // creamos un metodo para simular que la gallina pone un huevo
    public void ponerHuevo() {
        huevosPuestos++;
        System.out.println("Gallina " + idGallina + " puso un huevo. Total: " + huevosPuestos);
    }
    
    // creamos un metodo para simular el envejecimiento de la gallina
    public void envejecer() {
        edad++;
        System.out.println("Gallina " + idGallina + " ahora tiene " + edad + " anios.");
    }
    
    // creamos un metodo para mostrar el estado actual de la gallina 
    public void mostrarEstado() {
        System.out.println("Gallina ID: " + idGallina);
        System.out.println("Edad: " + edad);
        System.out.println("Huevos puestos: " + huevosPuestos);
        System.out.println("_________________________");
    }
    
    public int getEdad() { return edad; }
    public int getHuevosPuestos() { return huevosPuestos; } 
}
