/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio25t5;

import java.util.InputMismatchException;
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
 /*Método que muestra mensaje y devuelve float. Maneja excepción en el caso de que no sea float*/
    public static float pedirFloat(String mensaje) {
        Scanner input = new Scanner(System.in);
        boolean entradaCorrecta = false;
        float userInput = 0f;
        do {
            try {
                System.out.print(mensaje);
                userInput = input.nextFloat();
                entradaCorrecta = true;
            } catch (InputMismatchException e) {
                System.out.println("Error! Debe introducir un numero decimal!");
                input.next();
            }
        } while (!entradaCorrecta);
        return userInput;
    }

    /*Método que muestra mensaje y devuelve String.*/
    public static String pedirString(String mensaje) {
        Scanner input = new Scanner(System.in);
        System.out.print(mensaje);
        return input.nextLine();
    }

    /*Método que muestra mensaje y devuelve int. Maneja excepción en el caso de que no sea int*/
    public static int pedirInt(String mensaje) {
        Scanner input = new Scanner(System.in);
        boolean entradaCorrecta = false;
        int userInput = 0;
        do {
            try {
                System.out.print(mensaje);
                userInput = input.nextInt();
                entradaCorrecta = true;
            } catch (InputMismatchException e) {
                System.out.println("Error! Debe introducir un numero entero!");
                input.next();
            }
        } while (!entradaCorrecta);
        return userInput;
    }

    /*Método para mostrar la lista de las CPUs*/
    public static void mostrarListaCPUs() {
        System.out.println("""
                           1.- Intel Core i5-12400F
                           2.- AMD Ryzen 7 7800X3D
                           3.- Intel Core i9-14900K
                           4.- AMD Ryzen 5 5600
                           5.- Intel Core i7-13700K
                           """);
    }

    /*Metodo para elegir el modelo de la CPU. Devuelve String con el modelo*/
    public static String elegirModeloCPU() {
        boolean opcionElegida;  //Boolean para comprobar si se ha elegido la opcion
        String CPU = "";    //Declaro la variable String a devolver
        do {
            mostrarListaCPUs(); //Muestro la lista de CPUs
            opcionElegida = true;   //Inicializo aquí a TRUE para no tener que ponerlo en cada case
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
                    opcionElegida = false;  //En el caso que no haya elegido ninguna opcion 1-5, es FALSE
            }
        } while (!opcionElegida);   //Itero mientras la opcion no sea válida
        return CPU;
    }

    /*Método para asignarles valor a los atributos de la superclase Ordenador*/
    public static void asignarDatosOrdenador(Ordenador o) {
        //Declaro las variables que se solicitan en base a una restriccion
        int capacidadHDD;
        float precio;
        o.setCantidadRAM(pedirInt("Introduzca la cantidad de RAM: "));
        do {    //Mientras que la capacidad del disco duro no sea multiplo de 5 sigo pidiendo
            capacidadHDD = pedirInt("Introduzca la capacidad del disco duro: ");
            if (capacidadHDD % 5 != 0) {
                System.out.println("Error! Debe introducir una capacidad de disco duro multiplo de 5!");
            }
        } while (capacidadHDD % 5 != 0);
        o.setCapacidadHDD(capacidadHDD);
        o.setModeloCPU(elegirModeloCPU());
        o.setModeloGPU(pedirString("Introduzca el modelo de la GPU: "));
        do {    //Mientras el precio sea negativo sigo pidiendo
            precio = pedirFloat("Introduzca el precio (>0): ");
            if (precio < 0) {
                System.out.println("Error! El precio debe ser > 0!");
            }
        } while (precio < 0);
        o.setPrecio(precio);
    }

    /*Método para asignarles valor a los atributos de la subclase Servidor*/
    public static void asignarDatosServidor(Servidor s) {
        //Asignacion de atributos de la clase Servidor
        float tamanioMonitor;   //Declaro la variable que se solicita en base a una restriccion
        do {    //Mientras que el tamaño de monitor <=14 sigo pidiendo
            tamanioMonitor = pedirFloat("Introduzca un tamanio del monitor(>14 pulgadas): ");
            if (tamanioMonitor <= 14f) {
                System.out.println("Error! Debe introducir un tamanio del monitor > 14 pulgadas!");
            }
        } while (tamanioMonitor <= 14f);
        s.setTamanioMonitor(tamanioMonitor);
        s.setModeloRaton(pedirString("Introduzca el modelo del raton: "));
        s.setModeloTeclado(pedirString("Introduzca el modelo del teclado: "));

        //Asignacion de atributos de la superclase Ordenador
        asignarDatosOrdenador(s);
    }

    /*Método para asignarles valor a los atributos de la subclase Portatil*/
    public static void asignarDatosPortatil(Portatil p) {
        //Asignacion de atributos de la clase Portatil
        p.setMarca(pedirString("Introduzca la marca: "));
        p.setPeso(pedirFloat("Introduzca peso: "));
        p.setTamanioPantalla(pedirFloat("Introduzca un tamanio de pantalla: "));

        //Atributos de la superclase Ordenador
        asignarDatosOrdenador(p);
    }

    public static void main(String[] args) {
        /*
        se crearán 2 objetos de la clase Servidor y 2 de la clase
     * Portátil mediante un constructor que reciba los parámetros. También se
     * crearán 1 objetos de la clase Servidor y 1 de la clase Portátil mediante
     * el constructor por defecto, por lo que necesitarás llamar posteriormente
     * a los métodos “establecer...” para asignar los valores que te indique el
     * usuario a los atributos del objeto
         */
        //Creo 2 objetos de la clase Servidor mediante constructor parametrizado
        Servidor s0 = new Servidor(32, 1200, "CPU s0", "GPU s0", 514.15f, 19f, "Teclado s0", "Raton s0");
        Servidor s1 = new Servidor(64, 250, "CPU s1", "GPU s1", 147.64f, 22f, "Teclado s1", "Raton s1");
        //Creo 2 objetos de la clase Portatil mediante constructor parametrizado
        Portatil p0 = new Portatil(16, 120, "CPU p0", "GPU p0", 16542.3f, "ASUS", 22f, 4.5f);
        Portatil p1 = new Portatil(32, 10, "CPU p1", "GPU p1", 1242.40f, "HP", 26.5f, 5.7f);
        
        // Creo un objeto de la clase Servidor y otro de la clase Portatil con el constructor por defecto
        Portatil p2 = new Portatil();
        Servidor s2 = new Servidor();

        //Solicito al usuario que introduzca los datos del servidor haciendo uso de asignarDatosServidor()
        System.out.println("Introduzca los datos del Servidor 2: ");
        asignarDatosServidor(s2);
        System.out.println("----------------------");

        //Solicito al usuario que introduzca los datos del servidor haciendo uso de asignarDatosPortatil()
        System.out.println("Introduzca los datos del Portatil 2: ");
        asignarDatosPortatil(p2);
        System.out.println("----------------------");

        //Muestro los datos de los Servidores y Portatiles
        System.out.println("Datos del portatil 0: ");
        p0.mostrar();
        System.out.println("----------------------");
        System.out.println("Datos del portatil 1: ");
        p1.mostrar();
        System.out.println("----------------------");
        System.out.println("Datos del portatil 2: ");
        p2.mostrar();
        System.out.println("----------------------");
        System.out.println("Datos del servidor 0: ");
        s0.mostrar();
        System.out.println("----------------------");
        System.out.println("Datos del servidor 1: ");
        s1.mostrar();
        System.out.println("----------------------");
        System.out.println("Datos del servidor 2: ");
        s2.mostrar();
    }

}
