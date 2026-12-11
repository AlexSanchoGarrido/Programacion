/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3t6;

/**
 *
 * @author Alexis Sancho
 * @since 11 dic 2026
 */
public class Cuadrado extends FiguraGeometrica {

    private float lado;

    //Constructor por defecto
    public Cuadrado() {
        super();
        this.lado = 0f;
    }
    
    //Metodos abstractos de la superclase
    @Override
    public float calcularArea(){
        return this.lado*this.lado;
    }
    @Override
    public float calcularPerimetro(){
        return this.lado*4f;
    }

    //Constructor parametrizado
    public Cuadrado(String color, float lado) {
        super(color);
        this.lado = lado;
    }

    //Getters y setters
    public float getLado() {
        return this.lado;
    }

    public void setLado(float lado) {
        this.lado = lado;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Lado: " + this.lado);
    }

    @Override
    public String toString() {
        return super.toString() + ", Lado: " + lado;
    }
}
