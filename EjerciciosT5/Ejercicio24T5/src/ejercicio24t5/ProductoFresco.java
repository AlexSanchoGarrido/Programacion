/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24t5;
//Comentario para subida
/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */
public class ProductoFresco extends Producto {

    private String fechaEnvasado;
    private String paisOrigen;

    //Constructor por defecto
    public ProductoFresco() {
        super();
        this.fechaEnvasado = "";
        this.paisOrigen = "";
    }

    //Constructor parametrizado
    public ProductoFresco(String fechaCaducidad, int numLote, String fechaEnvasado, String paisOrigen) {
        super(fechaCaducidad, numLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    //Getters y setters
    public void setFechaEnvasado(String f) {
        this.fechaEnvasado = f;
    }

    public String getFechaEnvasado() {
        return this.fechaEnvasado;
    }

    public void setPaisOrigen(String p) {
        this.paisOrigen = p;
    }

    public String getPaisOrigen() {
        return this.paisOrigen;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Fecha de Envasado: " + this.fechaEnvasado);
        System.out.println("Pais de origen: " + this.paisOrigen);
    }

    @Override
    public String toString() {
        return super.toString() + "Fecha de Envasado: " + this.fechaEnvasado + ", Pais de origen: " + this.paisOrigen;
    }
}
