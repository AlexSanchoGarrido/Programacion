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
public abstract class Animal {

    private String nombre;
    private int edad;
    private float peso;

    //Constructor por defecto
    public Animal() {
        this.nombre = "";
        this.edad = 0;
        this.peso = 0f;
    }

    //Metodos abstract
    public abstract void mostrarSonido();

    public abstract void mostrarAlimentacion();

    public abstract void mostrarHabitat();

    public abstract void mostrarNombreCientifico();

    //Constructor parametrizado
    public Animal(String nombre, int edad, float peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("Peso: " + this.peso);
    }

    @Override
    public String toString() {
        return "Nombre: " + this.nombre + ", Edad: " + this.edad + ", Peso: " + this.peso;
    }
}
