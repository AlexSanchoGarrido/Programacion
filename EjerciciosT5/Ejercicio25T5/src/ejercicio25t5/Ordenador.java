/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25t5;
//Comentario para subida
/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */

/*
Ordenador contiene los siguientes atributos: cantidad de memoria
RAM, capacidad del disco duro, modelo de procesador, modelo de tarjeta gráfica y
precio.*/
public class Ordenador {

    private int cantidadRAM;
    private int capacidadHDD;
    private String modeloCPU;
    private String modeloGPU;
    private float precio;

    //Constructor por defecto
    public Ordenador() {
        this.cantidadRAM = 0;
        this.capacidadHDD = 0;
        this.modeloCPU = "";
        this.modeloGPU = "";
        this.precio = 0f;
    }

    //Constructor parametrizado
    public Ordenador(int cantidadRAM, int capacidadHDD, String modeloCPU, String modeloGPU, float precio) {
        this.cantidadRAM = cantidadRAM;
        this.capacidadHDD = capacidadHDD;
        this.modeloCPU = modeloCPU;
        this.modeloGPU = modeloGPU;
        this.precio = precio;
    }

    //Getters y setters
    public int getCantidadRAM() {
        return this.cantidadRAM;
    }

    public void setCantidadRAM(int cantidadRAM) {
        this.cantidadRAM = cantidadRAM;
    }

    public int getCapacidadHDD() {
        return this.capacidadHDD;
    }

    public void setCapacidadHDD(int capacidadHDD) {
        this.capacidadHDD = capacidadHDD;
    }

    public String getModeloCPU() {
        return this.modeloCPU;
    }

    public void setModeloCPU(String modeloCPU) {
        this.modeloCPU = modeloCPU;
    }

    public String getModeloGPU() {
        return this.modeloGPU;
    }

    public void setModeloGPU(String modeloGPU) {
        this.modeloGPU = modeloGPU;
    }

    public float getPrecio() {
        return this.precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Cantidad de RAM: "+this.cantidadRAM);
        System.out.println("Capacidad de HDD: "+this.capacidadHDD);
        System.out.println("Modelo de CPU: "+this.modeloCPU);
        System.out.println("Modelo de GPU: "+this.modeloGPU);
        System.out.println("Precio: "+this.precio);
    }
    
    @Override
    public String toString(){
        return "Cantidad de RAM: "+this.cantidadRAM+", Capacidad de HDD: "+this.capacidadHDD+", Modelo de CPU: "+this.modeloCPU+
                ", Modelo de GPU: "+this.modeloGPU+", Precio: "+this.precio;
    }
}
