/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio6t6;

/**
 *
 * @author Alexis Sancho
 * @since 16 dic 2026
 */
public class Ejercicio6T6 {

    /**
     * @param args the command line arguments
     */
    public static void mostrarMetodosInterfaz(Transformable t, String cadBusqueda) {
        System.out.println("Concatenar todo: " + t.concatenarTodo());
        System.out.println("Iniciales: " + t.getIniciales());
        System.out.println("Numero de vocales: " + t.contarVocales());
        System.out.println("Cadena mas larga: " + t.obtenerCadenaMasLarga());
        System.out.println("Cadena a buscar: " + cadBusqueda);
        if (t.buscarCadena(cadBusqueda)) {
            System.out.println("Cadena encontrada.");
        } else {
            System.out.println("Cadena NO encontrada.");
        }
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        // Creo un objeto de la clase Libro
        Libro l1 = new Libro("Romancero gitano", "Federico Garcia Lorca", "Poesia");
        System.out.println("Libro l1: ");
        l1.mostrar();
        mostrarMetodosInterfaz(l1, "Poesia");

        Persona p1 = new Persona("Pedro", "Sanchez", "Perico");
        p1.mostrar();
        mostrarMetodosInterfaz(p1, "Juan");

        Transformable t1 = new Libro("Nada", "Carmen Laforet", "Novela");
        mostrarMetodosInterfaz(t1, "Nada");

    }

}
