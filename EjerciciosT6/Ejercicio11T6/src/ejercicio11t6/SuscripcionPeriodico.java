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
public class SuscripcionPeriodico extends Suscripcion {

    private float precio;

    //Constructor por defecto
    public SuscripcionPeriodico() {
        super();
        precio = 0f;
    }

    //Constructor parametrizado
    public SuscripcionPeriodico(float precioBase) {
        super(precioBase);
        precio = precioBase + (precioBase * 0.1f);
    }

    //Getters y setters
    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Precio subscripcion periodico: " + this.precio);
    }
}
