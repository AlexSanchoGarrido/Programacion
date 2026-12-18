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
public class Suscripcion {

    private float precioBase;

    //Constructor por defecto
    public Suscripcion() {
        this.precioBase = 0f;
    }

    //Constructor parametrizado
    public Suscripcion(float precioBase) {
        this.precioBase = precioBase;
    }

    //Getters y setters
    public void setPrecioBase(float precioBase) {
        this.precioBase = precioBase;
    }

    public float getPrecioBase() {
        return precioBase;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Precio base: " + this.precioBase);
    }
}
