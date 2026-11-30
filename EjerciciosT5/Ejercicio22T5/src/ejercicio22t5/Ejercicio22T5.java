/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio22t5;

import java.util.Scanner;

/**
 *
 * @author Alexis Sancho
 * @since 30 nov 2026
 */
public class Ejercicio22T5 {

    /**
     * Utiliza un constructor para establecer el nombre de cada producto, su
     * precio y su stock. Establécelos tú al crear el objeto, no hace falta que
     * se los pidas al usuario. • Realiza un método en el que le muestre al
     * usuario un menú para que elija que producto comprar y luego le pregunte
     * cuantas unidades desea de él. Luego se le preguntará si desea comprar
     * otro producto o salir. Por último se le mostrará el importe total de la
     * compra. • Actualiza el valor del stock de un producto cuando el usuario
     * lo compre. En caso de que el usuario pida más unidades de las que quedan
     * se le avisará por pantalla del error, se le comunicarán las unidades
     * restantes y le volverá a mostrar el menú para que elija un producto. Para
     * ello, necesitarás un método para comprobar el stock, que devolverá true o
     * false en función de si hay o no hay stock suficiente.
     */
    public static float precioCompra = 0f;

    public static void mostrarProductos(Producto p1, Producto p2, Producto p3) {
        System.out.println("Pulse 1 para comprar " + p1.getNombre() + " cuyo precio es de " + p1.getPrecio() + " euros y el stock es de: "
                + p1.getStock() + " unidades.");
        System.out.println("Pulse 2 para comprar " + p2.getNombre() + " cuyo precio es de " + p2.getPrecio() + " euros y el stock es de: "
                + p2.getStock() + " unidades.");
        System.out.println("Pulse 3 para comprar " + p3.getNombre() + " cuyo precio es de " + p3.getPrecio() + " euros y el stock es de: "
                + p3.getStock() + " unidades.");
    }
    
    public static void aumentarPrecioCompra(float precio, int unidades){
        precioCompra += precio * (float)unidades;
    }

    public static void compra(Producto p) {
        System.out.println("Has elegido comprar " + p.getNombre());
        int unidades = MetodosInput.pedirInt("Cuantas unidades desea?");
        if (p.restarStock(unidades)) {
            System.out.println("Venta realizada con exito.");
            aumentarPrecioCompra(p.getPrecio(), unidades);
        }
    }

    public static void menu(Producto p1, Producto p2, Producto p3) {
        int option = 0; //Variable para las opciones del menu
        boolean opcionCompra; //Variable para controlar si se ha realizado venta
        boolean salir = false;  //variable para salir del menu
        System.out.println("-- Bienvenido a la Tienda de Mascotas --");
        do {
            mostrarProductos(p1, p2, p3);   //Muestro las opciones -productos- a comprar
            option = MetodosInput.pedirInt("Introduzca una opcion: ");
            opcionCompra = true;
            switch (option) {
                case 1:
                    compra(p1); //Realiza una compra del producto 1
                    break;
                case 2:
                    compra(p2); //Realiza una compra del producto 2
                    break;
                case 3:
                    compra(p3); //Realiza una compra del producto 3
                    break;
                default:    //En el caso en que el user se confunda de opcion
                    System.out.println("Error. Opcion no valida. Las opciones son 1-3");
                    opcionCompra = false;
            }
            if (opcionCompra) {   //Para saber si la opcion era de compra y solicitar si quiere continuar
                salir = !MetodosInput.deseaContinuar();
            }
        } while (!salir);
    }

    public static void mostrarTotal() {
        System.out.println("El total de su compra asciende a " + precioCompra + " euros.\nMuchas gracias. Vuelva cuando quiera.");

    }

    public static void main(String[] args) {
        // Creo tres objetos de la clase Producto
        Producto p1 = new Producto("Peces", 7.60f, 100);
        Producto p2 = new Producto("Tortugas", 21.35f, 20);
        Producto p3 = new Producto("Canarios", 16.95f, 25);

        menu(p1, p2, p3);
        mostrarTotal();
    }

}
