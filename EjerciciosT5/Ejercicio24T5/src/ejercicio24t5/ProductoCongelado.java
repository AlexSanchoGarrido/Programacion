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
public class ProductoCongelado extends Producto {

    private float temperaturaCongelacion;

    //Constructor por defecto
    public ProductoCongelado() {
        super();
        this.temperaturaCongelacion = 0f;
    }

    //Constructor parametrizado
    public ProductoCongelado(String fechaCaducidad, int numLote, float temperaturaCongelacion) {
        super(fechaCaducidad, numLote);
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    //Getters y setters
    public float getTemperaturaCongelacion() {
        return this.temperaturaCongelacion;
    }

    public void setTemperaturaCongelacion(float c) {
        this.temperaturaCongelacion = c;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Temperatura de Congelacion: " + this.temperaturaCongelacion);
    }

    @Override
    public String toString() {
        return super.toString() + ", Temperatura de Congelacion: " + this.temperaturaCongelacion;
    }
}
