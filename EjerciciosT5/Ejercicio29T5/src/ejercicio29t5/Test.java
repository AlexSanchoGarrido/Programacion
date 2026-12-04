/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio29t5;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Test {

    /**
     * crearás 3 objetos de la clase Examen, pidiéndole datos al usuario y
     * pasándoselos a un constructor por parámetros. Además, esta clase
     * contendrá diversos métodos para pedir los datos al usuario y comprobar su
     * veracidad: que día esté entre 1 y 31, mes entre 1 y 12, año entre 1900 y
     * 2016, hora entre 0 y 23, y minuto entre 0 y 60. En caso de que el usuario
     * se equivoque al introducir un dato, se lo volveremos a pedir las veces
     * que hagan falta. Por último, mostrarás la información de los objetos
     * creados.
     */
    public static String pedirString(String mensaje) {
        Scanner input = new Scanner(System.in);
        System.out.print(mensaje);
        return input.nextLine();
    }

    public static int pedirInt(String mensaje) {
        Scanner input = new Scanner(System.in);
        boolean entradaCorrecta = false;
        int userInput = 0;
        do {
            try {
                System.out.print(mensaje);
                userInput = input.nextInt();
                entradaCorrecta = true;
            } catch (InputMismatchException e) {
                System.out.println("Error! Debe introducir un numero entero!");
                input.next();
            }
        } while (!entradaCorrecta);
        return userInput;
    }

    public static boolean fechaCorrecta(String fecha) {
        int dec = (int) fecha.charAt(0);
        int uni = (int) fecha.charAt(1);
        if (dec > 51 || (dec == 51 && uni > 49)) {
            return false;
        } else {
            return true;
        }
    }

    public static String pedirFecha() {
        Scanner input = new Scanner(System.in);
        String fecha = "";
        do {
            fecha = pedirString("Introduzca una fecha (DD/MM/YYYY): ");
            if(!fechaCorrecta(fecha)){
                System.out.println("Error! La fecha debe");
            }
        } while (!fechaCorrecta(fecha));
        return fecha;
    }

    public static String pedirHora() {
        Scanner input = new Scanner(System.in);
        String fecha = "";
        do {
            fecha = pedirString("Introduzca una fecha (DD/MM/YYYY): ");
        } while (!fechaCorrecta(fecha));
        return fecha;
    }

    public static void main(String[] args) {
        // Creo tres objetos de la clase Examen:
        Examen e1 = new Examen(pedirString("Introduzca el nombre: "), pedirInt("Introduzca el aula: "), pedirFecha(), pedirHora());
    }

}
