/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio7t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Radio implements ControlRemoto {

    private boolean encendido;
    private float emisora;
    private int volumen;

    //Constructor por defecto
    public Radio() {
        this.encendido = false;
        this.emisora = 0;
        this.volumen = 0;
    }

    //Constructor parametrizado
    public Radio(boolean encendido, float emisora, int volumen) {
        this.encendido = encendido;
        this.emisora = emisora;
        this.volumen = volumen;
    }

    // Metodos de la interfaz
    //si la radio está encendida, se apague.
    @Override
    public void apagar() {
        if (this.encendido) {
            this.encendido = false;
        }
    }

    // si la radio no está encendida, se encienda.
    @Override
    public void encender() {
        if (!this.encendido) {
            this.setEncendido(true);
        }
    }

    //si la radio está encendida, se decrementa en 5 el valor del volumen.
    @Override
    public void bajarVolumen() {
        if (this.encendido) {
            this.volumen -= 5;
        }
    }

    //si la radio está encendida, se incrementa en 5 el valor del volumen.
    @Override
    public void subirVolumen() {
        if (this.encendido) {
            this.volumen += 5;
        }
    }

    //si la radio está encendida, le asigna al atributo emisora el valor pasado por parámetro.
    @Override
    public void cambiarCanal(float emisora) {
        if (this.encendido) {
            this.emisora = emisora;
        }
    }

    //Getters y setters
    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    public float getCanal() {
        return emisora;
    }

    public void setCanal(float emisora) {
        this.emisora = emisora;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Encendido: " + this.encendido);
        System.out.println("Canal: " + this.emisora);
        System.out.println("Volumen: " + this.volumen);

    }
}
