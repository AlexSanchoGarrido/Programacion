/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio7t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Ejercicio7T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        * Crea una clase Test en la que instancies un objeto de la clase
        Televisor, la enciendas, muestres su información, subas el
        volumen 3 veces, muestres el volumen actual, cambies de canal,
        bajes el volumen, la apagues y muestres de nuevo su
        información.
        • Haz lo mismo con un objeto de la clase Radio.
         */
        //Creo un objeto de la clase Television
        Televisor t1 = new Televisor();
        System.out.println("Television t1: ");
        t1.encender(); // La enciendo
        t1.mostrar();   //Muestro su informacion
        for (int i = 0; i < 3; i++) {
            t1.subirVolumen();      //Subo el volumen 3 veces
        }
        System.out.println("Volumen actual: " + t1.getVolumen()); //Muestro el volumen actual
        t1.cambiarCanal(4); //Cambio de canal
        t1.apagar();    //La apago
        t1.mostrar();   //Muestro su informacion
        System.out.println("---------------------------");

        //Creo un objeto de la clase Radio
        Radio r1 = new Radio();
        System.out.println("Radio r1: ");
        r1.encender(); // La enciendo
        r1.mostrar();   //Muestro su informacion
        for (int i = 0; i < 3; i++) {
            r1.subirVolumen();      //Subo el volumen 3 veces
        }
        System.out.println("Volumen actual: " + r1.getVolumen()); //Muestro el volumen actual
        r1.cambiarCanal(98.0f); //Cambio de canal
        System.out.println("Nueva frecuencia: " + r1.getCanal());
        r1.apagar();    //La apago
        r1.mostrar();   //Muestro su informacion
    }

}
