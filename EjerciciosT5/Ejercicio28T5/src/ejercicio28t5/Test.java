/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio28t5;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static float pedirFloat(String mensaje) {
        Scanner input = new Scanner(System.in);
        boolean entradaCorrecta = false;
        float userInput = 0f;
        do {
            try {
                System.out.print(mensaje);
                userInput = input.nextFloat();
                entradaCorrecta = true;
            } catch (InputMismatchException e) {
                System.out.println("Error! Debe introducir un numero decimal!");
                input.next();
            }
        } while (!entradaCorrecta);
        return userInput;
    }

    public static void main(String[] args) {
        // Creo el objeto de tipo Consumo
        Consumo c1 = new Consumo(pedirFloat("Introduzca kilometros recorridos (km): "), pedirFloat("Introduzca litros consumidos (L): "),
                pedirFloat("Introduzca velocidad media (km/h): "), pedirFloat("Introduzca precio de gasolina (€/L):"));

        System.out.println("------------");
        System.out.print("Tiempo empleado en realizar el viaje: ");
        System.out.println(c1.getTiempo()+" h");
        System.out.print("Consumo medio del vehiculo: ");
        System.out.println(c1.consumoMedio() +"L/100kms");
        System.out.print("Precio medio del viaje: ");
        System.out.println(c1.consumoEuros()+ " (Euros/100kms)");
    }

}
