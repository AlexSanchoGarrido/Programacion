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
public class Ornitorrinco extends Mamifero implements Oviparo {

    private int numHuevos;

    //Constructor por defecto
    public Ornitorrinco() {
        super();
        this.numHuevos = 0;
    }

    //Constructor parametrizado
    public Ornitorrinco(int numHuevos, String nombre, String sexo, String color, int edad) {
        super(nombre, sexo, color, edad);
        this.numHuevos = numHuevos;
    }

    //Metodos de la interface
    @Override
    public String obtenerMensajeOviparo(){
        return "El "+this.getClass().getSimpleName()+" es un "+super.getClass().getSimpleName()+" oviparo.";
    }

    @Override
    public void ponerHuevo(){
        this.setNumHuevos(this.getNumHuevos()+1);
    }

    @Override
    public void incubarHuevo(){
        this.setNumHuevos(this.getNumHuevos()-1);
    }

    @Override
    public void mostrarNumHuevos(){
        System.out.println("Numero de huevos: "+this.getNumHuevos());
    }

    //Getters y setters
    public int getNumHuevos() {
        return numHuevos;
    }

    public void setNumHuevos(int numHuevos) {
        this.numHuevos = numHuevos;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Numero de huevos: " + this.numHuevos);
    }
}
