/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio27t5;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Almacen {

    private float cantidadPapas; //En kgs
    private float cantidadChocos;

    //Constructor por defecto
    public Almacen() {
        this.cantidadPapas = 0f;
        this.cantidadChocos = 0f;
    }

    //Constructor parametrizado
    public Almacen(float cantidadPapas, float cantidadChocos) {
        this.cantidadPapas = cantidadPapas;
        this.cantidadChocos = cantidadChocos;
    }

    //Metodos de la clase
    //Devuelve el número de clientes que puede atender el restaurante
    public int getComensales() {
        int numClientes = 0;
        if (this.getCantidadPapas() < 0.3f) { //Cantidad minima para 1 cliente (1KG papa -> 3 clientes)
            System.out.println("No hay suficientes patatas ni para 1 cliente.");
        } else if (this.getCantidadChocos() < 0.5f / 3f) {   //Cantidad minima para 1 cliente (0.5KG choco -> 3 clientes)
            System.out.println("No hay suficientes chocos ni para 1 cliente.");
        } else {  //El numero de clientes que se puede atender es el minimo entre la cantidad de RACIONES de papas y chocos por 3 clientes
            numClientes = (int) ((Math.min(this.getCantidadPapas(), this.getCantidadChocos() * 2f)) * 3.0f);
        }
        return numClientes;
    }

    //Añade x kilos de chocos a los ya existentes.
    public void addChocos(int x) {
        this.setCantidadChocos(this.getCantidadChocos() + x);
    }

    //Añade x kilos de papas a las ya existentes.
    public void addPapas(int x) {
        this.setCantidadPapas(this.getCantidadPapas() + x);
    }

    //Muestra por pantalla los kilos de chocos que hay en el almacén.
    public void showChocos() {
        System.out.print("Cantidad de chocos en el almacen: ");
        System.out.println(this.getCantidadChocos());
    }
    
    //Muestra por pantalla los kilos de papas que hay en el almacén.
    public void showPapas() {
        System.out.print("Cantidad de papas en el almacen: ");
        System.out.println(this.getCantidadPapas());
    }

    //Getters y setters
    public void setCantidadPapas(float cantidadPapas) {
        this.cantidadPapas = cantidadPapas;
    }

    public void setCantidadChocos(float cantidadChocos) {
        this.cantidadChocos = cantidadChocos;
    }

    public float getCantidadPapas() {
        return this.cantidadPapas;
    }

    public float getCantidadChocos() {
        return this.cantidadChocos;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Cantidad de papas: " + this.cantidadPapas);
        System.out.println("Cantidad de Chocos: " + this.cantidadChocos);
    }

    @Override
    public String toString() {
        return "Cantidad de papas: " + this.cantidadPapas + ", Cantidad de chocos: " + this.cantidadChocos;
    }
}
