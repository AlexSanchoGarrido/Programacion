/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package ejercicio24t5;

/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */
public class Test {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo un objeto de cada clase con los constructores parametrizados respectivos
        ProductoFresco pf = new ProductoFresco("15-12-2026", 2445, "02-12-2026", "España");
        ProductoRefrigerado pr = new ProductoRefrigerado("19-12-2026", 4515, 5498);
        ProductoCongelado pc = new ProductoCongelado("31-12-2026", 612345, -7.5f);
        
        //Muestro los tres objetos
        System.out.println("Producto fresco 1: ");
        pf.mostrar();
        System.out.println("Producto refrigerado 1: ");
        pr.mostrar();
        System.out.println("Producto congeladfo 1: ");
        pc.mostrar();
    }

}
