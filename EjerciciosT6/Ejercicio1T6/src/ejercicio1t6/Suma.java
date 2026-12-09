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
public class Suma extends Calculadora {

    private float sumando;

    //Constructor por defecto
    public Suma() {
        super();
        sumando = 0f;
    }

    //Constructor parametrizado
    public Suma(float numero, float sumando) {
        super(numero);
        this.sumando = sumando;
    }
    
    //Implementación del método abstracto de Calculadora:
    @Override
    public void realizarOperacion(){
        float numero = this.getNumero();
        float sumando = this.getSumando();
        System.out.println("La suma de "+numero+" + "+sumando+" es: "+(numero+sumando));
    }

    //Getters y setters
    public float getSumando() {
        return sumando;
    }

    public void setSumando(float sumando) {
        this.sumando = sumando;
    }

    //mostrar() y toString()
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Sumando: "+this.sumando);
    }
    
    @Override
    public String toString(){
        return super.toString()+", Sumando: "+this.sumando;
    }
}
