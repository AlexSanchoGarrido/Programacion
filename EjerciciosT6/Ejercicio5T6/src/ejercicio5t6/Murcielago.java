/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio5t6;

/**
 *
 * @author Alexis Sancho
 * @since 16 dic 2026
 */
public class Murcielago extends Mamifero implements Volador {

    private float metrosAlturaVuelo;

    //Constructor por defecto
    public Murcielago() {
        super();
        this.metrosAlturaVuelo = 0f;
    }

    //Constructor parametrizado
    public Murcielago(float metrosAlturaVuelo, String nombre, String sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.metrosAlturaVuelo = metrosAlturaVuelo;
    }

    //Metodos de la interfaz
    @Override
    public String obtenerMensajeVolador(){
        return "El "+this.getClass().getSimpleName()+" es un animal volador.";
    }

    @Override
    public void aumentarAltura(){
        this.setMetrosAlturaVuelo(this.getMetrosAlturaVuelo()+5f);
    }

    @Override
    public void bajarAltura(){
        this.setMetrosAlturaVuelo(this.getMetrosAlturaVuelo()-5f);
    }

    @Override
    public void mostrarAlturaVuelo(){
        System.out.println("Metros de altura en vuelo: "+this.getMetrosAlturaVuelo());
    }

    //Getters y setters
    public float getMetrosAlturaVuelo() {
        return metrosAlturaVuelo;
    }

    public void setMetrosAlturaVuelo(float metrosAlturaVuelo) {
        this.metrosAlturaVuelo = metrosAlturaVuelo;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Metros altura de vuelo: ");
    }

}
