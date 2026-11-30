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
public class Vehiculo {

    private String matricula;
    private String modelo;
    private int potenciaCV;

    //Constructor por defecto
    public Vehiculo() {
        this.matricula = "";
        this.modelo = "";
        this.potenciaCV = 0;
    }

    //Constructor parametrizado
    public Vehiculo(String matricula, String modelo, int potenciaCV) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.potenciaCV = potenciaCV;
    }

    //Getters y setters
    public void setMatricula(String m) {
        this.matricula = m;
    }

    public void setModelo(String m) {
        this.modelo = m;
    }

    public void setPotenciaCV(int p) {
        this.potenciaCV = p;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getModelo() {
        return this.modelo;
    }

    public int getPotenciaCV() {
        return this.potenciaCV;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Matricula: " + this.matricula);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("PotenciaCV: " + this.potenciaCV);
    }
    
    @Override
    public String toString(){
        return "Matricula: "+this.matricula+", Modelo: "+this.modelo+", PotenciaCV: "+this.potenciaCV;
    }
}
