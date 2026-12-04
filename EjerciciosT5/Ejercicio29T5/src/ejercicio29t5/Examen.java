/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio29t5;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Examen {

    private String nombre;
    private int aula;
    private String fecha;   //dd/mm/aaaa,
    private String hora;    //hh:mm

    //Constructor por defecto
    public Examen() {
        this.nombre = "";
        this.aula = 0;
        this.fecha = "";
        this.hora = "";
    }

    //Constructor parametrizado
    public Examen(String nombre, int aula, String fecha, String hora) {
        this.nombre = "";
        this.aula = 0;
        this.fecha = "";
        this.hora = "";
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAula() {
        return aula;
    }

    public void setAula(int aula) {
        this.aula = aula;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Aula: "+this.aula);
        System.out.println("Fecha: "+this.fecha);
        System.out.println("Hora: "+this.hora);
    }
    
    @Override
    public String toString(){
        return "Nombre: "+this.nombre+", Aula: "+this.aula+", Fecha: "+this.fecha+", Hora: "+this.hora;
    }
}
