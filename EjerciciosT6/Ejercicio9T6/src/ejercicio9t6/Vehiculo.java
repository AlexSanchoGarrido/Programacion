/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio9t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Vehiculo implements Gravable {

    private int cc;
    private String matricula;
    private String dniPropietario;

    //Constructor por defecto
    public Vehiculo() {
        this.cc = 0;
        this.matricula = "";
        this.dniPropietario = "";
    }

    //Constructor parametrizado
    public Vehiculo(int cc, String matricula, String dniPropietario) {
        this.cc = cc;
        this.matricula = matricula;
        this.dniPropietario = dniPropietario;
    }

    // Metodos de la interfaz
    @Override
    public float calcularImpuesto() {
        float impuesto = 12f;

        if (this.cc >= 3000) {
            impuesto = 152f;
        } else if (this.cc >= 2000) {
            impuesto = 122f;
        } else if (this.cc >= 1500) {
            impuesto = 71f;
        } else if (this.cc >= 1000) {
            impuesto = 34f;
        }

        return impuesto;
    }

    //Getters y setters
    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getDniPropietario() {
        return dniPropietario;
    }

    public void setDniPropietario(String dniPropietario) {
        this.dniPropietario = dniPropietario;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Cilindrada: " + this.cc);
        System.out.println("Matricula: " + this.matricula);
        System.out.println("DNI del Propietario: " + this.dniPropietario);
    }

}
