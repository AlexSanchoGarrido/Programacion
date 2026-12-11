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
public class TrianguloRectangulo extends Triangulo {

    //Constructor por defecto
    public TrianguloRectangulo() {
        super();
    }

    //Metodos abstractos de la superclase FiguraGeomtrica y Rectangulo
    @Override
    public float calcularArea() {
        return super.calcularArea();
    }

    @Override
    public float calcularPerimetro() {
        return this.calcularHipotenusa() + this.getBase() + this.getAltura();
    }

    //Metodos de la clase
    @Override
    public float calcularHipotenusa() {
        return (float) (Math.sqrt(Math.pow(this.getBase(), 2d) + Math.pow(this.getAltura(), 2d)));
    }

    @Override
    public String tipoTriangulo() {
        String tipo = "";
        if (this.getBase() == this.getAltura()) {
            tipo = "Isosceles";
        } else {
            tipo = "Escaleno";
        }
        return tipo;
    }

    //Constructor parametrizado
    public TrianguloRectangulo(String color, float base, float altura) {
        super(color, base, altura);
    }

    //Getters y setters son todos de Triangulo
    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
