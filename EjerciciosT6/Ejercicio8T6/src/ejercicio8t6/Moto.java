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
public class Moto extends Vehiculo {

    private boolean haciendoCaballito;

    //Constructor por defecto
    public Moto() {
        super();
        haciendoCaballito = false;
    }

    //Constructor parametrizado
    public Moto(float velocidad, boolean haciendoCaballito) {
        super(velocidad);
        this.haciendoCaballito = haciendoCaballito;
    }

    // Metodos abstractos de la superclase
    //mostrarMovimiento. Muestra el mensaje “El coche está circulando a ... km/h”.
    @Override
    public void mostrarMovimiento() {
        System.out.println("La moto esta circulando a " + this.getVelocidad() + " km/h.");
    }

    // Metodos de la clase
    public void hacerCaballito() {
        if (!this.haciendoCaballito) {
            this.haciendoCaballito = true;
            System.out.println("La moto esta haciendo un caballito. La velocidad aumenta.");
            this.setVelocidad(this.getVelocidad() + 15f);
        } else {
            System.out.println("La moto ya esta haciendo un caballito.");
        }
    }

    //Getters y setters
    public boolean isHaciendoCaballito() {
        return this.haciendoCaballito;
    }

    public void setHaciendoCaballito(boolean haciendoCaballito) {
        this.haciendoCaballito = haciendoCaballito;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Haciendo caballito: " + this.haciendoCaballito);
    }
}
