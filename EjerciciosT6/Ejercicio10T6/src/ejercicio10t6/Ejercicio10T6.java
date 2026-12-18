/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio10t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Ejercicio10T6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declaro varios objetos de la clase Electrodomestico
        Electrodomestico frigorifico = new Electrodomestico(0.15f, 0.20f, "A++");
        Electrodomestico lavadora = new Electrodomestico(0.50f, 0.20f, "A+");
        Electrodomestico television = new Electrodomestico(0.10f, 0.20f, "A");
        Electrodomestico aireAcondicionado = new Electrodomestico(1.50f, 0.20f, "B");

        // Muestro los consumos en 10h y en 24h
        System.out.println("Consumo de frigorífico en 10h: " + frigorifico.calcularConsumo(10f) + " kw");
        System.out.println("Consumo de frigorífico en 24h: " + frigorifico.calcularConsumo(24f) + " kw");
        System.out.println("Consumo de lavadora en 10h: " + lavadora.calcularConsumo(10f) + " kw");
        System.out.println("Consumo de lavadora en 24h: " + lavadora.calcularConsumo(24f) + " kw");
        System.out.println("Consumo de television en 10h: " + television.calcularConsumo(10f) + " kw");
        System.out.println("Consumo de television en 24h: " + television.calcularConsumo(24f) + " kw");
        System.out.println("Consumo de aireAcondicionado en 10h: " + aireAcondicionado.calcularConsumo(10f) + " kw");
        System.out.println("Consumo de aireAcondicionado en 24h: " + aireAcondicionado.calcularConsumo(24f) + " kw");

        // Muestro las facturas en 24 y en 100h
        System.out.println("Factura de frigorífico en 24h: " + frigorifico.calcularFactura(24) + " euros");
        System.out.println("Factura de frigorífico en 100h: " + frigorifico.calcularFactura(100) + " euros");
        System.out.println("Factura de lavadora en 24h: " + lavadora.calcularFactura(24) + " euros");
        System.out.println("Factura de lavadora en 100h: " + lavadora.calcularFactura(100) + " euros");
        System.out.println("Factura de television en 24h: " + television.calcularFactura(24) + " euros");
        System.out.println("Factura de television en 100h: " + television.calcularFactura(100) + " euros");
        System.out.println("Factura de aireAcondicionado en 24h: " + aireAcondicionado.calcularFactura(24) + " euros");
        System.out.println("Factura de aireAcondicionado en 100h: " + aireAcondicionado.calcularFactura(100) + " euros");
    }

}
