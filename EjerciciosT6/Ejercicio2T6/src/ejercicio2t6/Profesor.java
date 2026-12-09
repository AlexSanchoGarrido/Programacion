/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2t6;

/**
 *
 * @author Alexis Sancho
 * @since 9 dic 2026
 */
public class Profesor extends Persona {

    private String especialidad;

    //Constructor por defecto
    public Profesor() {
        super();
        this.especialidad = "";
    }

    //Constructor parametrizado
    public Profesor(String nombre, String especialidad) {
        super(nombre);
        this.especialidad = especialidad;
    }

    //Implementacion del metodo abstracto de la clase Persona
    @Override
    public String saludar() {
        return "Hola, soy el profesor " + this.getNombre() + " y soy de la especialidad de " + this.getEspecialidad();
    }

    //Getters y setters
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Especialidad: " + especialidad);
    }

    @Override
    public String toString() {
        return super.toString() + ", Especialidad: " + this.especialidad;
    }
}
