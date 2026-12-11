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
public abstract class FiguraGeometrica {

    private String color;

    //Constructor por defecto
    public FiguraGeometrica() {
        this.color = "";
    }

    //Métodos abstractos
    public abstract float calcularArea();

    public abstract float calcularPerimetro();

    //Constructor parametrizado
    public FiguraGeometrica(String color) {
        this.color = color;
    }

    //Getters y setters
    public String getColor() {
        return this.color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Color: " + this.color);
    }

    @Override
    public String toString() {
        return "Color: " + this.color;
    }
}
