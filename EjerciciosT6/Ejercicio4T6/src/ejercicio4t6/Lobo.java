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
public class Lobo extends Canido {

    //Constructor por defecto
    public Lobo() {
        super();
    }

    //Constructor parametrizado
    public Lobo(String nombre, int edad, float peso) {
        super(nombre, edad, peso);
    }

    //Metodos abstract de la superclase Animal
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido es aullido.");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion es carnivora.");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitat es el bosque.");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifico es Canis lupus.");
    }
    //Getters y setters son los de la superclase
    //mostrar() y toString() son los de la superclase
    @Override
    public String toString(){
        return super.toString()+", Lobo";
    }
}
