/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio25t5;

import java.util.Scanner;

/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */
public class Test {

    /**
     * La clase Test contendrá los métodos estáticos necesarios para controlar
     * que el usuario introduzca los datos correctos. Además, contiene el método
     * main donde se crearán 2 objetos de la clase Servidor y 2 de la clase
     * Portátil mediante un constructor que reciba los parámetros. También se
     * crearán 1 objetos de la clase Servidor y 1 de la clase Portátil mediante
     * el constructor por defecto, por lo que necesitarás llamar posteriormente
     * a los métodos “establecer...” para asignar los valores que te indique el
     * usuario a los atributos del objeto.
     */
    /*ORDENADOR: A la hora de que el usuario cree un objeto, en la clase Test, deberemos
controlar que la capacidad del disco duro sea múltiplo de 5, el modelo de
procesador lo permitirá elegir entre una lista, y el precio siempre sea mayor que 0.*/
 /*SERVIDOR: A la hora de que el usuario cree un objeto,
en la clase Test, deberemos controlar que el tamaño del monitor sea mayor que 14.
(en caso de que el usuario no lo cumpla deberemos volvérselo a pedir, tantas veces
como sea necesario.)
    *
     */
    public static float pedirFloat(String mensaje) {
        Scanner input = new Scanner(System.in);
        System.out.print(mensaje);
        return input.nextFloat();
    }

    public static String pedirString(String mensaje) {
        Scanner input = new Scanner(System.in);
        System.out.print(mensaje);
        return input.nextLine();
    }

    public static int pedirInt(String mensaje) {
        Scanner input = new Scanner(System.in);
        System.out.print(mensaje);
        return input.nextInt();
    }

    public static void mostrarListaCPUs() {
        System.out.println("""
                           1.- Intel Core i5-12400F
                           2.- AMD Ryzen 7 7800X3D
                           3.- Intel Core i9-14900K
                           4.- AMD Ryzen 5 5600
                           5.- Intel Core i7-13700K
                           """);
    }
/*Para hacer push TODO quitar*/
    public static String elegirModeloCPU() {
        boolean opcionElegida = true;
        String CPU = "";
        do {
            mostrarListaCPUs();
            switch (pedirInt("Elija una CPU de la lista (1-10): ")) {
                case 1:
                    CPU = "Intel Core i5-12400F";
                    System.out.println("CPU Elegida:" + CPU);
                    break;
                case 2:
                    CPU = "AMD Ryzen 7 7800X3D";
                    System.out.println("CPU Elegida:" + CPU);
                    break;
                case 3:
                    CPU = "Intel Core i9-14900K";
                    System.out.println("CPU Elegida:" + CPU);
                    break;
                case 4:
                    CPU = "AMD Ryzen 5 5600";
                    System.out.println("CPU Elegida:" + CPU);
                    break;
                case 5:
                    CPU = "Intel Core i7-13700K";
                    System.out.println("CPU Elegida:" + CPU);
                    break;
                default:
                    System.out.println("Error! Debe introducir una opcion entre 1-5!");
                    opcionElegida = false;
            }
        } while (!opcionElegida);
        return CPU;
    }

    public static float pedirPrecio() {
        Scanner input = new Scanner(System.in);
        float precio = 0f;
        do {
            System.out.print("Introduzca el precio: ");
            precio = input.nextFloat();
            if (precio < 0) {
                System.out.println("Error! El precio debe ser > 0!");
            }
        } while (precio < 0);
        return precio;
    }

    public static void asignarDatosOrdenador(Servidor s) {
        int capacidadHDD;
        s.setCantidadRAM(pedirInt("Introduzca la cantidad de RAM: "));
        capacidadHDD = pedirInt("Introduzca la capacidad del disco duro: ");
        while (capacidadHDD % 5 != 0) {
            System.out.println("Error! Debe introducir una capacidad de disco duro multiplo de 5!");
            capacidadHDD = pedirInt("Introduzca la capacidad del disco duro: ");
        }
        s.setModeloCPU(elegirModeloCPU());
        s.setModeloGPU(pedirString("Introduzca el modelo de la GPU: "));
        s.setPrecio(pedirPrecio());
    }

    public static void asignarDatosServidor(Servidor s) {
        //Le asigno los datos mediante los setters
        float tamanioMonitor = pedirFloat("Introduzca un tamanio del monitor(>14 pulgadas): ");
        while (tamanioMonitor <= 14f) {
            System.out.println("Error! Debe introducir un tamanio del monitor > 14 pulgadas!");
            tamanioMonitor = pedirFloat("Introduzca un tamanio del monitor(>14 pulgadas): ");
        }
        s.setTamanioMonitor(tamanioMonitor);
        s.setModeloRaton(pedirString("Introduzca el modelo del raton: "));
        s.setModeloTeclado(pedirString("Introduzca el modelo del raton: "));

        asignarDatosOrdenador(s);
    }

    public static void main(String[] args) {
        // Creo un objeto de la clase Servidor y otro de la clase Portatil con el constructor por defecto
        Portatil p1 = new Portatil();
        Servidor s1 = new Servidor();

        asignarDatosServidor(s1);

    }

}
