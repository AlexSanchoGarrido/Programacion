/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ejercicio23t5;

/**
 *
 * @author Alexis Sancho
 * @since 30 nov 2026
 */
public class Taxi extends Vehiculo{
    private int numeroLicencia;
    
    //Constructor por defecto
    public Taxi(){
        super();
        this.numeroLicencia = 0;
    }
    
    //Constructor parametrizado
    public Taxi(String matricula, String modelo, int potenciaCV, int numeroLicencia){
        super(matricula, modelo, potenciaCV);
        this.numeroLicencia = numeroLicencia;
    }
    
    //Getters y setters
    public void setNumeroLicencia(int n){
        this.numeroLicencia = n;
    }
    
    public int getNumeroLicencia(){
        return this.numeroLicencia;
    }
    
    //mostrar() y toString()
    public void mostrar(){
        super.mostrar();
        System.out.println("Numero Licencia: "+numeroLicencia);
    }
    
    public String toString(){
        return super.toString()+", Numero Licencia: "+numeroLicencia;
    }
}
