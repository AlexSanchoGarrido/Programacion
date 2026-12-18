/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio8t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public abstract class Vehiculo {

    private float velocidad;

    //Constructor por defecto
    public Vehiculo() {
        this.velocidad = 0f;
    }

    //Constructor parametrizado
    public Vehiculo(float velocidad) {
        this.velocidad = velocidad;
    }

    //Metodos abstractos
    public abstract void mostrarMovimiento();

    //Getters y setters
    public float getVelocidad() {
        return this.velocidad;
    }

    public void setVelocidad(float velocidad) {
        this.velocidad = velocidad;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Velocidad: " + this.velocidad);
    }
}
