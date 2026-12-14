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
public class Gato extends Felino {

    //Constructor por defecto
    public Gato() {
        super();
    }

    //Constructor parametrizado
    public Gato(String nombre, int edad, float peso) {
        super(nombre, edad, peso);
    }

    //Metodos abstract de la superclase Animal
    @Override
    public void mostrarSonido() {
        System.out.println("El sonido es maullido.");
    }

    @Override
    public void mostrarAlimentacion() {
        System.out.println("La alimentacion es ratones.");
    }

    @Override
    public void mostrarHabitat() {
        System.out.println("El habitat es domestico.");
    }

    @Override
    public void mostrarNombreCientifico() {
        System.out.println("El nombre cientifico es Felis silvestris catus.");
    }
    //Getters y setters son los de la superclase
    //mostrar() y toString() son los de la superclase
    @Override
    public String toString(){
        return super.toString()+", Gato";
    }
}
