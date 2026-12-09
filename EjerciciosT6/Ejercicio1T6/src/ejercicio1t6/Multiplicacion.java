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
public class Multiplicacion extends Calculadora {

    private float multiplicador;

    //Constructor por defecto
    public Multiplicacion() {
        super();
        multiplicador = 0f;
    }

    //Constructor parametrizado
    public Multiplicacion(float numero, float multiplicador) {
        super(numero);
        this.multiplicador = multiplicador;
    }
    
    //Implementación del método abstracto de Calculadora:
    @Override
    public void realizarOperacion(){
        float numero = this.getNumero();
        float multiplicador = this.getMultiplicador();
        System.out.println("La  multiplicación de "+numero+" * "+multiplicador+" es: "+(numero*multiplicador));
    }

    //Getters y setters
    public float getMultiplicador() {
        return multiplicador;
    }

    public void setMultiplicador(float multiplicador) {
        this.multiplicador = multiplicador;
    }

    //mostrar() y toString()
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Sumando: "+this.multiplicador);
    }
    
    @Override
    public String toString(){
        return super.toString()+", Sumando: "+this.multiplicador;
    }
}
