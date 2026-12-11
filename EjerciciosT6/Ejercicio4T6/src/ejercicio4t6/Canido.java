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
public abstract class Canido extends Animal {

    //Constructor por defecto
    public Canido() {
        super();
    }

    //Constructor parametrizado
    public Canido(String nombre, int edad, float peso) {
        super(nombre, edad, peso);
    }

    //Getters y setters son los de la superclase
    //mostrar() y toString()
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Familia: Canidos");
    }
    
    @Override
    public String toString(){
        return super.toString()+", Familia: Canidos";
    }
}
