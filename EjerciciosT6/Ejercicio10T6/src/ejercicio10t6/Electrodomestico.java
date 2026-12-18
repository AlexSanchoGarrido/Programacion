/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio10t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Electrodomestico implements ConsumoEnergetico {

    private float kwh;
    private float precioKwh;
    private String eficiencia;

    //Constructor por defecto
    public Electrodomestico() {
        this.kwh = 0f;
        this.precioKwh = 0f;
        this.eficiencia = "";
    }

    //Constructor parametrizado
    public Electrodomestico(float kwh, float preciokwh, String eficiencia) {
        this.kwh = kwh;
        this.precioKwh = preciokwh;
        this.eficiencia = eficiencia;
    }

    // Metodos de la interfaz
    @Override
    public float calcularConsumo(float horasDeUso) {
        float factorEficiencia = 0f;
        switch (this.eficiencia) {
            case "A++":
                factorEficiencia = 0.5f;
                break;
            case "A+":
                factorEficiencia = 0.7f;
                break;
            case "A":
                factorEficiencia = 1f;
                break;
            case "B":
                factorEficiencia = 1.2f;
        }
        return horasDeUso * this.kwh * factorEficiencia;
    }

    @Override
    public float calcularFactura(float horasDeUso) {
        return this.precioKwh * this.calcularConsumo(horasDeUso);
    }

    //Getters y setters
    public float getKwh() {
        return kwh;
    }

    public void setKwh(float kwh) {
        this.kwh = kwh;
    }

    public float getPrecioKwh() {
        return precioKwh;
    }

    public void setPrecioKwh(float precioKwh) {
        this.precioKwh = precioKwh;
    }

    public String getEficiencia() {
        return eficiencia;
    }

    public void setEficiencia(String eficiencia) {
        this.eficiencia = eficiencia;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Kwh: " + this.kwh);
        System.out.println("Precio Kwh: " + this.precioKwh);
        System.out.println("Eficiencia: " + this.eficiencia);
    }
}
