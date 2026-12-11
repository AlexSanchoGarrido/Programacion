/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio4t6;

/**
 *
 * @author Alexis Sancho
 * @since 11 dic 2026
 */
public class Ejercicio4T6 {

    /**
     * @param args the command line arguments
     */
    
    public static void mostrarDatos(Animal a){
        System.out.println("Animal: "+a.getNombre());
        a.mostrarAlimentacion();
        a.mostrarHabitat();
        a.mostrarNombreCientifico();
        a.mostrarSonido();
        System.out.println("------------------------");
    }
    
    public static void main(String[] args) {
        //Instancio un objeto de la clase Perro
        Perro p1  = new Perro("Perro 1", 12, 29.56f);
        mostrarDatos(p1);
        
        //Instancio un objeto de la clase Lobo
        Lobo lob1  = new Lobo("Lobo 1", 6, 45.12f);
        mostrarDatos(lob1);
        
        //Instancio un objeto de la clase Leon
        Leon leo1  = new Leon("Leon 1", 1, 9.66f);
        mostrarDatos(leo1);
        
        //Instancio un objeto de la clase Gato
        Gato g1  = new Gato("gato 1", 25, 19.66f);
        mostrarDatos(g1);
        
        //Creo los objetos a partir de la superclase
        //Perro
        Animal a1;
        a1 = new Perro("Perro 2",24,14.25f);
        mostrarDatos(a1);
        //Lobo
        a1 = new Lobo("Lobo 2",59,45.15f);
        mostrarDatos(a1);
        //Leon
        a1 = new Leon("Leon 2",155,154.15f);
        mostrarDatos(a1);
        //Gato
        a1 = new Gato("Gato 2",12,15.75f);
        mostrarDatos(a1);
        
    }

}
