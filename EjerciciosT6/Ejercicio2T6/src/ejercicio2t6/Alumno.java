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
public class Alumno extends Persona {

    private String grupo;

    //Constructor por defecto
    public Alumno() {
        super();
        this.grupo = "";
    }

    //Constructor parametrizado
    public Alumno(String nombre, String grupo) {
        super(nombre);
        this.grupo = grupo;
    }

    //Implementacion del metodo abstracto de la clase Persona
    @Override
    public String saludar() {
        return "Hola, soy el alumno " + this.getNombre() + " y soy del grupo de " + this.getGrupo();
    }

    //Getters y setters
    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Especialidad: " + grupo);
    }

    @Override
    public String toString() {
        return super.toString() + ", Especialidad: " + this.grupo;
    }
}
