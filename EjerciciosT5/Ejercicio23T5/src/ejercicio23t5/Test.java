/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio23t5;

/**
 *
 * @author Alexis Sancho
 * @since 30 nov 2026
 */
public class Test {

    /**
     * En ella crea un objeto taxi y un objeto autobús utilizando un constructor
     * que reciba como parámetros los valores de los atributos.
     */
    public static void main(String[] args) {
        // Creo un objeto taxi y un objeto autobus con constructor parametrizado
        Taxi t1 = new Taxi("CC1545B", "Superb", 110, 5522);
        Autobus a1 = new Autobus("BA5268J", "Man", 150, 30);

        //Creo un objeto de tipo Taxi con el constructor por defecto
        Taxi t2 = new Taxi();
        //Le doy valores a sus atributos
        t2.setMatricula("1155FSK");
        t2.setModelo("Passat");
        t2.setNumeroLicencia(1484);
        t2.setPotenciaCV(120);

        //Creo un objeto de tipo Autobus con el constructor por defecto
        Autobus a2 = new Autobus();
        //Le doy valores a sus atributos
        a2.setMatricula("9551QJS");
        a2.setModelo("Mercedes");
        a2.setNumeroPlazas(50);
        a2.setPotenciaCV(170);
        
        //Muestro los datos de todos los objetos
        System.out.println("-- TAXI 1:");
        t1.mostrar();
        System.out.println("-- TAXI 2:");
        t2.mostrar();
        System.out.println("-- AUTOBUS 1:");
        a1.mostrar();
        System.out.println("-- AUTOBUS 2:");
        a2.mostrar();
    }

}
