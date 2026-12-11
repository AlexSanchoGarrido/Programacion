/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio4t6;

/**
 *
 * @author Alexis Sancho
 * @since 11 dic 2026
 */
public abstract class Felino extends Animal {

    //Constructor por defecto
    public Felino() {
        super();
    }

    //Constructor parametrizado
    public Felino(String nombre, int edad, float peso) {
        super(nombre, edad, peso);
    }

    //Getters y setters son los de la superclase
    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Familia: Felinos");
    }

    @Override
    public String toString() {
        return super.toString() + ", Familia: Felinos";
    }
}
