/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio9t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Ejercicio9T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo un objeto de la clase Persona
        Persona p1 = new Persona("11122234X", 152000f);
        //Creo un objeto de la clase Vehiculo
        Vehiculo v1 = new Vehiculo(1900, "XX1245XX", "77788899H");

        //Llamo a calcular impuesto:
        System.out.println("Persona 1: ");
        p1.mostrar();
        System.out.println("Impuestos de persona 1: " + p1.calcularImpuesto() + " euros.");
        System.out.println("----------------");
        System.out.println("Vehiculo 1: ");
        v1.mostrar();
        System.out.println("Impuestos de Vehiculo 1: " + v1.calcularImpuesto() + " euros.");
    }

}
