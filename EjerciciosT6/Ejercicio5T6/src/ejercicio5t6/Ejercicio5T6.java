/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio5t6;

/**
 *
 * @author Alexis Sancho
 * @since 16 dic 2026
 */
public class Ejercicio5T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creo un objeto de la clase Ornitorrinco
        Ornitorrinco o1 = new Ornitorrinco(0, "Perry", "Masculino", "Verde", 2);
        System.out.println("Datos de o1: ");
        o1.mostrar();
        System.out.println(o1.obtenerMensajeOviparo());
        System.out.println("-- o1 pone tres huevos: ");
        for (int i = 0; i < 3; i++) {
            o1.ponerHuevo();
        }
        o1.mostrarNumHuevos();
        System.out.println("-- o1 incuba 2 huevos: ");
        for (int i = 0; i < 2; i++) {
            o1.incubarHuevo();
        }
        o1.mostrarNumHuevos();
        System.out.println("---------------------");

        // Creo un objeto de la clase Murcielago
        Murcielago m1 = new Murcielago(14.5f, "Bartolo", "Masculino", "Negro", 15);
        System.out.println("Datos de m1: ");
        m1.mostrar();
        System.out.println(m1.obtenerMensajeVolador());
        System.out.println("-- m1 sube 30 metros de altura: ");
        for (int i = 0; i < 6; i++) {
            m1.aumentarAltura();
        }
        m1.mostrarAlturaVuelo();
        System.out.println("-- m1 baja 10 metros de altura: ");
        for (int i = 0; i < 2; i++) {
            m1.bajarAltura();
        }
        m1.mostrarAlturaVuelo();
    }

}
