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
public abstract class Triangulo extends FiguraGeometrica {

    private float base;
    private float altura;

    //Constructor por defecto
    public Triangulo() {
        super();
        this.base = 0f;
        this.altura = 0f;
    }

    //Metodos abstractos de la superclase
    @Override
    public float calcularArea() {
        return this.base * this.altura / 2f;
    }

    @Override
    public abstract float calcularPerimetro();
    
    //Metodos abstractos de triangulo
    public abstract float calcularHipotenusa();
    
    public abstract String tipoTriangulo();

    //Constructor parametrizado
    public Triangulo(String color, float base, float altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    //Getters y setters
    public float getBase() {
        return base;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public float getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Base: " + this.base);
        System.out.println("Altura: " + this.altura);
    }

    @Override
    public String toString() {
        return super.toString() + ", Base: " + this.base + ", Altura: " + this.altura;
    }
}
