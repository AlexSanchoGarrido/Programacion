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
public class Circulo extends FiguraGeometrica {

    private float radio;

    //Constructor por defecto
    public Circulo() {
        super();
        this.radio = 0f;
    }

    //Metodos abstractos de la superclase
    @Override
    public float calcularArea() {
        return (float) (Math.PI * Math.pow(this.radio, 2d));
    }

    @Override
    public float calcularPerimetro() {
        return (float) (2f * Math.PI * this.radio);
    }

    //Constructor parametrizado
    public Circulo(String color, float radio) {
        super(color);
        this.radio = radio;
    }

    //Getters y setters
    public float getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Radio: " + this.radio);
    }

    @Override
    public String toString() {
        return super.toString() + ", Radio: " + this.radio;
    }
}
