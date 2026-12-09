/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio1t6;

/**
 *
 * @author Alexis Sancho
 * @since 9 dic 2026
 */
public class Ejercicio1T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Instancio un objeto de la clase Suma
        Suma s1 = new Suma(10f, 8.5f);
        // Instancio un objeto de la clase Multiplicacion
        Multiplicacion m1 = new Multiplicacion(2.5f, 10f);
        // Instancio un objeto de la clase Potencia
        Potencia p1 = new Potencia(3.0f, 3f);
        
        //Pruebo el método realizarOperacion de cada objeto
        s1.realizarOperacion();
        m1.realizarOperacion();
        p1.realizarOperacion();
        
        //Uso de polimorfismo para crear cada uno de los objetos a partir de la Superclase
        Calculadora cal;
        cal = new Suma(260f, 187.15f);
        cal.realizarOperacion();
        cal = new Multiplicacion(15.4f, 2.5f);
        cal.realizarOperacion();
        cal = new Potencia(0f, 5f);
        cal.realizarOperacion();
    }

}
