/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;

/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */
//Comentario para subida
public class Producto {

    private String fechaCaducidad;
    int numLote;

    //Constructor por defecto
    public Producto() {
        this.fechaCaducidad = "";
        this.numLote = 0;
    }

    //Constructor parametrizado
    public Producto(String f, int n) {
        this.fechaCaducidad = f;
        this.numLote = n;
    }

    //Getters y setters
    public void setFechaCaducidad(String f) {
        this.fechaCaducidad = f;
    }

    public String getFechaCaducidad() {
        return this.fechaCaducidad;
    }

    public void setNumLote(int n) {
        this.numLote = n;
    }

    public int getNumLote() {
        return this.numLote;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Fecha Caducidad: " + this.fechaCaducidad);
        System.out.println("Numero de Lote: " + this.numLote);
    }

    @Override
    public String toString() {
        return "Fecha Caducidad: " + this.fechaCaducidad + ", Numero de Lote: " + this.numLote;
    }
}
