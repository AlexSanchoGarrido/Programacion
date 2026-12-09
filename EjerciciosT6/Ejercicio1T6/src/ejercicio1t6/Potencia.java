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
public class Potencia extends Calculadora {

    private float exponente;

    //Constructor por defecto
    public Potencia() {
        super();
        exponente = 0f;
    }

    //Constructor parametrizado
    public Potencia(float numero, float exponente) {
        super(numero);
        this.exponente = exponente;
    }
    
    //Implementación del método abstracto de Calculadora:
    @Override
    public void realizarOperacion(){
        float numero = this.getNumero();
        float exponente = this.getExponente();
        System.out.println("La potencia de "+numero+" elevado a "+exponente+" es: "+(Math.pow(numero, exponente)));
    }

    //Getters y setters
    public float getExponente() {
        return exponente;
    }

    public void setExponente(float exponente) {
        this.exponente = exponente;
    }

    //mostrar() y toString()
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Sumando: "+this.exponente);
    }
    
    @Override
    public String toString(){
        return super.toString()+", Sumando: "+this.exponente;
    }
}
