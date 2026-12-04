/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio26t5;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Ejercicio26T5 {

    public static int clientesConStockActual(int kgsPapas, int kgsChocos) {
        int numClientes = 0;
        if (kgsPapas < 0.3f) { //Cantidad minima para 1 cliente (1KG papa -> 3 clientes)
            System.out.println("No hay suficientes patatas ni para 1 cliente.");
        } else if (kgsChocos < 0.5f / 3f) {   //Cantidad minima para 1 cliente (0.5KG choco -> 3 clientes)
            System.out.println("No hay suficientes chocos ni para 1 cliente.");
        } else {  //El numero de clientes que se puede atender es el minimo entre la cantidad de RACIONES de papas y chocos por 3 clientes
            numClientes = (int) ((Math.min(kgsPapas, kgsChocos * 2f)) * 3.0f);
        }
        return numClientes;
    }

    public static void main(String[] args) {
        int kgsPapas = 1;
        int kgsChocos = 2;
        System.out.println("El numero de clientes con "+kgsPapas+"kgs de Papas y "+kgsChocos+"kgs de Chocos que "+
                "se pueden servir es de "+clientesConStockActual(kgsPapas, kgsChocos)+" clientes.");
    }

}
