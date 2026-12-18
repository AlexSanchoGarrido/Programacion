/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio11t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Carrito implements Descontable, Pagable {

    private float total;        // Precio total de la compra

    //Constructor por defecto
    public Carrito() {
        this.total = 0f;
    }

    //Constructor parametrizado
    public Carrito(float total) {
        this.total = total;
    }

    // Metodos de la interfaz Descontable
    @Override
    public void aplicarDescuento(float descuento) {
        this.total = this.total - (this.total * descuento * 0.01f);
    }

    // Metodos de la interfaz Pagable
    //El pago con tarjeta suma al total una comisión de 5€
    @Override
    public float pagoTarjeta() {
        return this.total + 5f;
    }

    // El pago en efectivo no tiene comisión.
    @Override
    public float pagoEfectivo() {
        return this.total;
    }

    // El pago con Paypal suma una comisión del 3% sobre el total.
    @Override
    public float pagoPaypal() {
        return this.total * 0.03f;
    }

    //Al procesar el pago, se aplica, en su caso, el descuento y se pregunta al usuario el sistema de pago que quiere utilizar.
    @Override
    public void procesarPago() {
        // Si la compra es superior a 50€, se aplica el 10%
        if (this.total > 50f) {
            aplicarDescuento(10);
        }
    }

    //Getters y setters
    public float getTotal() {
        return total;
    }

    public void setTotal(float total) {
        this.total = total;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Total: " + this.total);
    }
}
