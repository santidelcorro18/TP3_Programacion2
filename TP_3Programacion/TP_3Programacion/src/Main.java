/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Carla
 */
public class Main {
    public static void main(String[] args) {
        // Ejercicio 1
        
        Estudiante e = new Estudiante();
        e.nombre = "Santino";
        e.apellido = "Del corro";
        e.curso = "Programacion 2";
        e.calificacion = 6.5;
        
        e.mostrarInfo();
        
        e.subirCalificacion(2.0);
        e.mostrarInfo();
        
        e.bajarCalificacion(1.0);
        e.mostrarInfo();
        
        // Ejercicio 2
        
        Mascota m = new Mascota();
        m.nombre = "pipoca";
        m.tipo = "gato";
        m.edad = 5;
        m.mostrarInfo();
        
        m.cumplirAnios();
        m.mostrarInfo();
        
        m.cambiarNombre("Michi");
        m.mostrarInfo();
        
        // Ejercicio 3 
        
        Libro L1 = new Libro("Cien anios de soledad", "El senior de los anillos", 2006);
        L1.mostrarInfo(); 
        
        L1.setAnioPublicacion(1000);
        System.out.println("Despues de intentar setear 1000 -> Anio: " + L1.getAnioPublicacion());
        
        System.out.println(L1);
        
        // Ejercicio 4 
        
        Gallina g1 = new Gallina(1, 2);
        Gallina g2 = new Gallina(2, 3);
        
        g1.mostrarEstado();
        g1.ponerHuevo();
        g1.envejecer();
        g1.mostrarEstado();
        
        g2.mostrarEstado();
        g2.ponerHuevo();
        g2.ponerHuevo();
        g2.envejecer();
        g2.mostrarEstado();
        
        // Ejercicio 5
        NaveEspacial n1 = new NaveEspacial("Voyager1", 50);
        
        n1.mostrarEstado();
        n1.despegar();
        n1.avanzar(5);
        n1.mostrarEstado();
        n1.recargarCombustible(45);
        n1.avanzar(16);
        n1.mostrarEstado();
        
    }
    
}
