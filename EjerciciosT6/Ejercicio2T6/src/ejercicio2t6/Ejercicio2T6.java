/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio2t6;

/**
 *
 * @author Alexis Sancho
 * @since 9 dic 2026
 */
public class Ejercicio2T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Instancio un objeto de la sublase Profesor
        Profesor p1 = new Profesor("Pepe", "Redes");
        //Instancio un objeto de la subclase Alumno
        Alumno a1 = new Alumno("Juan", "1DAM");
        //Pruebo el método saludar()
        System.out.println("Saludo de objeto profesor: ");
        System.out.println(p1.saludar());;
        System.out.println("Saludo de objeto alumno: ");
        System.out.println(a1.saludar());;
        //Polimorfismo para crear cada uno de los objetos a partir de la superclase Persona
        Persona per1;
        per1 = new Profesor("Paco", "Sistemas");
        System.out.println("Saludo de objeto Persona instanciada como Profesor");
        System.out.println(per1.saludar());;
        per1 = new Alumno("Maria", "1ASIR");
        System.out.println("Saludo de objeto Persona instanciada como Alumno");
        System.out.println(per1.saludar());;
    }

}
