/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1t6;

/**
 *
 * @author Alexis Sancho
 * @since 9 dic 2026
 */
public abstract class Calculadora {

    private float numero;

    //Constructor por defecto
    public Calculadora() {
        this.numero = 0f;
    }

    //Constructor parametrizado
    public Calculadora(float numero) {
        this.numero = numero;
    }
    
    //Metodo abstracto
    public abstract void realizarOperacion();

    //Getters y setters
    public void setNumero(float numero) {
        this.numero = numero;
    }

    public float getNumero() {
        return this.numero;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Numero: " + this.numero);
    }

    @Override
    public String toString() {
        return "Numero: " + this.numero;
    }
}
