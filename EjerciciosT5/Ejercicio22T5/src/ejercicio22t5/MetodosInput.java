/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio22t5;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alexis Sancho
 * @since 30 nov 2026
 */
public class MetodosInput {

    public static int pedirInt(String mensaje) {
        Scanner input = new Scanner(System.in);
        int numero = 0;
        boolean entradaCorrecta = false;
        do {
            try {
                System.out.print(mensaje);
                numero = input.nextInt();
                entradaCorrecta = true;
            } catch (InputMismatchException e) {
                System.out.println("Error! Debe introducir un numero entero.\n-----------------------");
                input.next();
            }
        } while (!entradaCorrecta);
        return numero;
    }

    public static boolean deseaContinuar() {
        Scanner input = new Scanner(System.in);
        boolean continua = false;
        boolean entradaCorrecta = false;
        String inputUser;
        do {
            System.out.print("Desea continuar? (si/no): ");
            inputUser = input.nextLine();
            if (inputUser.equalsIgnoreCase("si")) {
                continua = true;
                entradaCorrecta = true;
            } else if (inputUser.equalsIgnoreCase("no")) {
                continua = false;
                entradaCorrecta = true;
            } else {
                System.out.println("Error! Debe introducir \"Si\" o \"No\"");
            }
        } while (!entradaCorrecta);
        return continua;
    }
}
