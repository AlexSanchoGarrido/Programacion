/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio5t6;

/**
 *
 * @author Alexis Sancho
 * @since 16 dic 2026
 */
public class Mamifero {
    private String nombre;
    private String sexo;
    private String color;
    private int edad;
    
    //Constructor por defecto
    public Mamifero(){
        this.nombre = "";
        this.sexo = "";
        this.color = "";
        this.edad = 0;
    }
    
    //Constructor parametrizado
    public Mamifero(String nombre, String sexo, String color, int edad){
        this.nombre = nombre;
        this.sexo = sexo;
        this.color = color;
        this.edad = edad;
    }
    
    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Sexo: "+this.sexo);
        System.out.println("Color: "+this.color);
        System.out.println("Edad: "+this.edad);
    }

    
}
