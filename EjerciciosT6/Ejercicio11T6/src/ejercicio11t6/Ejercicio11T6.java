/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio11t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Ejercicio11T6 {

    /**
     * @param args the command line arguments
     */
    
    public static void mostrarMenu(Suscripcion susPer, Suscripcion susTv){
        System.out.println("Datos de la Suscripcion de Periodico: ");
        susPer.mostrar();
        System.out.println("Datos de la Suscripcion de TV: ");
        susTv.mostrar();
    }
    
    public static int pedirOpcion(){
        int opcion = 0;
        do{
            System.out.println("""
                               MENU:
                               1.- Suscripcion de Periodico
                               2.- Suscripcion de TV
                               """);
        }while(opcion != 1 || opcion != 2);
        return opcion;
    }
    
    public static void menu(){
        // Creo un objeto de la clase SuscripcionPeriodico y otro de SuscripcionTV
        //Suscripcion de Periodico de 25€
        SuscripcionPeriodico susPer = new SuscripcionPeriodico(25f);
        //Suscripcion de TV de 45.99€
        SuscripcionTv susTv = new SuscripcionTv(45.99f);
        //Creo un objeto de tipo carrito
        
        mostrarMenu(susPer, susTv);
        
        int opcion = pedirOpcion();
        
    }
    
    public static void main(String[] args) {
        menu();
    }

}
