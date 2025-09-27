/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class NaveEspacial {
    
    // creamos los atributos
    private String nombre;
    private double combustible; 
    private final double maxCombustible = 100; 
    
    // creamos un constructor
    public NaveEspacial(String nombre, double combustibleInicial) {
        this.nombre = nombre;
        if(combustibleInicial > maxCombustible) {
            this.combustible = maxCombustible;
        } else {
            this.combustible = combustibleInicial;
        }
    }
    
    // creamos un metodo para despegar
    public void despegar() {
        if(combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para despegar.");
        }
    }
    
    // creamos un metodo para avanzar una distancia determinada
    public void avanzar(double distancia) {
        double consumo = distancia * 5;
        if(consumo <= combustible) {
            combustible -= consumo;
            System.out.println(nombre + " avanzó " + distancia + " km. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para avanzar " + distancia + " km.");
        }
    }
    
    // creamos un metodo para recargar el combustible
    public void recargarCombustible(double cantidad) {
        if(combustible + cantidad > maxCombustible) {
            combustible = maxCombustible;
        } else {
            combustible += cantidad;
        }
        System.out.println(nombre + " recargó combustible. Nivel actual: " + combustible);
    }
    
    // creamos un metodo para mostrar el estado de la nave
     public void mostrarEstado() {
        System.out.println("Nave: " + nombre);
        System.out.println("Combustible: " + combustible);
        System.out.println("_________________________");
    }
}
