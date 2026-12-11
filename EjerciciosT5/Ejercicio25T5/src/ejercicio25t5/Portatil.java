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

/*La subclase Portátil contiene los siguientes atributos: marca, tamaño de
pantalla y peso.*/
public class Portatil extends Ordenador {

    private String marca;
    private float tamanioPantalla;
    private float peso;

    //Constructor por defecto
    public Portatil() {
        super();
        this.marca = "";
        this.tamanioPantalla = 0f;
        this.peso = 0f;
    }

    //Constructor parametrizado
    public Portatil(int cantidadRAM, int capacidadHDD, String modeloCPU, String modeloGPU, float precio,
            String marca, float tamanioPantalla, float peso) {
        super(cantidadRAM, capacidadHDD, modeloCPU, modeloGPU, precio);
        this.marca = marca;
        this.tamanioPantalla = tamanioPantalla;
        this.peso = peso;
    }
    //Getters y setters

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setTamanioPantalla(float tamanioPantalla) {
        this.tamanioPantalla = tamanioPantalla;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public String getMarca() {
        return marca;
    }

    public float getTamanioPantalla() {
        return tamanioPantalla;
    }

    public float getPeso() {
        return peso;
    }

    //mostrar() y toString()
    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Marca: " + this.marca);
        System.out.println("Tamanio de Pantalla: " + this.tamanioPantalla);
        System.out.println("Peso: " + this.peso);
    }

    @Override
    public String toString() {
        return super.toString() + ", Marca: " + this.marca + ", Tamanio de Pantalla: " + this.tamanioPantalla + ", Peso: " + peso;
    }

}
