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

public class ProductoRefrigerado extends Producto {

    private int codigoSupervision;

    //Constructor por defecto
    public ProductoRefrigerado() {
        super();
        this.codigoSupervision = 0;
    }

    //Constructor parametrizado
    public ProductoRefrigerado(String fechaCaducidad, int numLote, int codigoSupervision) {
        super(fechaCaducidad, numLote);
        this.codigoSupervision = codigoSupervision;
    }

    //Getters y setters
    public int getCodigoSupervision() {
        return this.codigoSupervision;
    }

    public void setCodigoSupervision(int c) {
        this.codigoSupervision = c;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Codigo de Supervision: " + this.codigoSupervision);
    }

    @Override
    public String toString() {
        return super.toString() + ", Codigo de Supervision: " + this.codigoSupervision;
    }
}
