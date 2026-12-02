/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio23t5;

/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */
public class Autobus extends Vehiculo{
    private int numeroPlazas;
    
    //Constructor por defecto
    public Autobus(){
        super();
        this.numeroPlazas = 0;
    }
    
    //Constructor parametrizado
    public Autobus(String matricula, String modelo, int potenciaCV, int n){
        super(matricula, modelo, potenciaCV);
        this.numeroPlazas = n;
    }
    
    //Getters y setters
    public void setNumeroPlazas(int n){
        this.numeroPlazas = n;
    }
    
    public int getNumeroPlazas(){
        return this.numeroPlazas;
    }
    
    //mostrar() y toString()
    public void mostrar(){
        super.mostrar();
        System.out.println("Numero plazas: "+this.numeroPlazas);
    }
    
    @Override
    public String toString(){
        return super.toString()+", Numero Plazas: "+this.numeroPlazas;
    }
    
}
