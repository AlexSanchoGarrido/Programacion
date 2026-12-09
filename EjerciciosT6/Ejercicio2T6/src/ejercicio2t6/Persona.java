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
public abstract class Persona {
    private String nombre;
    
    //Constructor por defecto
    public Persona(){
        this.nombre = "";
    }
    //Constructor parametrizado
    public Persona(String nombre) {
        this.nombre = nombre;
    }
    
    //Método abstracto
    public abstract String saludar();
    
    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Nombre: "+nombre);
    }
    
    @Override
    public String toString(){
        return "Nombre: "+this.nombre;
    }
    
}
