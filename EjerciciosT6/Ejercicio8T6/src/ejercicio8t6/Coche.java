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
public class Coche extends Vehiculo {

    private boolean aireEncendido;

    //Constructor por defecto
    public Coche() {
        super();
        aireEncendido = false;
    }

    //Constructor parametrizado
    public Coche(float velocidad, boolean aireEncendido) {
        super(velocidad);
        this.aireEncendido = aireEncendido;
    }

    // Metodos abstractos de la superclase
    //mostrarMovimiento. Muestra el mensaje “El coche está circulando a ... km/h”.
    @Override
    public void mostrarMovimiento() {
        System.out.println("El coche esta circulando a " + this.getVelocidad() + " km/h.");
    }

    // Metodos de la clase
    /*
    encenderAire. Si el aire no está encendido, lo enciende, muestra el mensaje “El coche ha
    encendido el aire. La velocidad se reduce” y decrementa el atributo velocidad en 10 km/h. Si el
    aire está encendido, muestra el mensaje “El aire ya está encendido”.
     */
    public void encenderAire() {
        if (!this.aireEncendido) {
            this.aireEncendido = true;
            System.out.println("El coche ha encendido el aire. La velocidad se reduce.");
            this.setVelocidad(this.getVelocidad() - 10f);
        } else {
            System.out.println("El aire ya esta encendido.");
        }
    }

    //Getters y setters
    public boolean isAireEncendido() {
        return this.aireEncendido;
    }

    public void setAireEncendido(boolean aireEncendido) {
        this.aireEncendido = aireEncendido;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Aire encendido: " + this.aireEncendido);
    }
}
