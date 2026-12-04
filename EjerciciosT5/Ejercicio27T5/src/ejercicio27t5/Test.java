/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio27t5;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo un objeto de tipo Almacen y lo inicializo
        Almacen a1 = new Almacen();
        a1.addChocos(20);
        a1.addPapas(10);
        a1.showChocos();
        a1.showPapas();
        System.out.println("Hay existencias para : "+a1.getComensales()+" clientes.");
    }

}
