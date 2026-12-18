/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio8t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Ejercicio8T6 {

    /**
     * @param args the command line arguments
     */
    public static void procesarVehiculo(Vehiculo vehiculo) {
        vehiculo.mostrarMovimiento();
        if (vehiculo instanceof Coche) {
            ((Coche) vehiculo).encenderAire();
        } else if (vehiculo instanceof Moto) {
            ((Moto) vehiculo).hacerCaballito();
        }
        vehiculo.mostrarMovimiento();
        System.out.println("---------------------");
    }

    public static void main(String[] args) {
        // Creo un objeto de la clase coche
        Coche c1 = new Coche(20.0f, false);

        // Creo un objeto de la clase Moto
        Moto m1 = new Moto(35.50f, false);

        //Creo dos objetos de Vehiculo instanciandolos como Coche y Moto
        Vehiculo v1 = new Coche(50f, false);
        Vehiculo v2 = new Moto(120.4f, false);

        // Proceso todos los vehiculos
        System.out.println("Coche 1: ");
        procesarVehiculo(c1);
        System.out.println("Moto 1: ");
        procesarVehiculo(m1);
        System.out.println("Vehiculo coche 2: ");
        procesarVehiculo(v1);
        System.out.println("Vehiculo moto 2: ");
        procesarVehiculo(v2);
    }

}
