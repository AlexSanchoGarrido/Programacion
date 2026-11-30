/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio22t5;

/**
 *
 * @author Alexis Sancho
 * @since 30 nov 2026
 */
public class Producto {

    private String nombre;
    private float precio;
    private int stock;

    //Constructor
    public Producto() {
        nombre = "";
        precio = 0f;
        stock = 0;
    }

    //Constructor parametrizado
    public Producto(String nombre, float precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //Metodos de la clase
    public boolean restarStock(int cantidad) {
        boolean exito = false;
        if (this.stock >= cantidad) {
            this.stock -= cantidad;
            exito = true;
        } else {
            System.out.println("Lo sentimos, solo disponemos de " + this.getStock() + " unidades.");
        }
        return exito;
    }

    

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setNombre(String n) {
        nombre = n;
    }

    public void setPrecio(float p) {
        precio = p;
    }

    public void setStock(int s) {
        stock = s;
    }

    //Mostrar y toString(
    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio: " + precio + ", Stock: " + stock;
    }

}
