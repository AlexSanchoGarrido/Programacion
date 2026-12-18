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
public class Persona implements Gravable {

    private String dni;
    private float ingresosAnuales;

    //Constructor por defecto
    public Persona() {
        this.dni = "";
        this.ingresosAnuales = 0f;
    }

    //Constructor parametrizado
    public Persona(String dni, float ingresosAnuales) {
        this.dni = dni;
        this.ingresosAnuales = ingresosAnuales;
    }

    // Metodos de la interfaz
    @Override
    public float calcularImpuesto() {
        float impuesto = 0.19f;
        if (ingresosAnuales >= 300000) {
            impuesto = 0.47f;
        } else if (ingresosAnuales >= 60000) {
            impuesto = 0.45f;
        } else if (ingresosAnuales >= 35200) {
            impuesto = 0.37f;
        } else if (ingresosAnuales >= 20200) {
            impuesto = 0.30f;
        } else if (ingresosAnuales >= 12450) {
            impuesto = 0.24f;
        }
        return this.ingresosAnuales * impuesto;
    }

    //Getters y setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public float getIngresosAnuales() {
        return ingresosAnuales;
    }

    public void setIngresosAnuales(float ingresosAnuales) {
        this.ingresosAnuales = ingresosAnuales;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("DNI: " + this.dni);
        System.out.println("Ingresos Anuales: " + this.ingresosAnuales);
    }
}
