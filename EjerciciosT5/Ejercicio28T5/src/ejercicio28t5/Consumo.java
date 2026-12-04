/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio28t5;

/**
 *
 * @author Alexis Sancho
 * @since 4 dic 2026
 */
public class Consumo {

    private float kms;        //Kilometros recorridos por el coche
    private float litros;   //Litros de combustible consumidos
    private float vmed;     //Velocidad media
    private float pgas;     //Precio de la gasolina

    //Constructor por defecto
    public Consumo() {
        this.kms = 0f;
        this.litros = 0f;
        this.vmed = 0f;
        this.pgas = 0f;
    }

    //Constructor parametrizado
    public Consumo(float kms, float litros, float vmed, float pgas) {
        this.kms = kms;
        this.litros = litros;
        this.vmed = vmed;
        this.pgas = pgas;
    }
    
    //Metodos de la clase
    // getTiempo. Indicará el tiempo empleado en realizar el viaje.
    public float getTiempo(){
        return this.kms/this.vmed;
    }
    
    //consumoMedio. Consumo medio del vehículo (en litros cada 100 kilómetros)
    public float consumoMedio(){
        return this.litros/(this.kms/100);
    }
    
    //consumoEuros. Consumo medio del vehículo (en euros cada 100 kilómetros)
    public float consumoEuros(){
        return this.consumoMedio()*this.getPrecioGasolina();
    }
    
    

    //Getters y setters
    public void setKms(float kms) {
        this.kms = kms;
    }

    public void setLitros(float litros) {
        this.litros = litros;
    }

    public void setVelocidadMedia(float velocidadMedia) {
        this.vmed = velocidadMedia;
    }

    public void setPrecioGasolina(float precioGasolina) {
        this.pgas = precioGasolina;
    }

    public float getKms() {
        return this.kms;
    }

    public float getLitros() {
        return this.litros;
    }

    public float getVelocidadMedia() {
        return this.vmed;
    }

    public float getPrecioGasolina() {
        return this.pgas;
    }
    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Kilometros: "+this.kms);
        System.out.println("Litros consumidos: "+this.litros);
        System.out.println("Velocidad media: "+this.vmed);
        System.out.println("Precio gasolina: "+this.pgas);
    }
    
    @Override
    public String toString(){
        return "Kilometros: "+this.kms+", Litros consumidos: "+this.litros+", Velocidad media: "+this.vmed+", Precio gasolina: "+this.pgas;
    }
}
