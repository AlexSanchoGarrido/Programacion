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
public class Televisor implements ControlRemoto {

    private boolean encendido;
    private int canal;
    private int volumen;

    //Constructor por defecto
    public Televisor() {
        this.encendido = false;
        this.canal = 0;
        this.volumen = 0;
    }

    //Constructor parametrizado
    public Televisor(boolean encendido, int canal, int volumen) {
        this.encendido = encendido;
        this.canal = canal;
        this.volumen = volumen;
    }

    // Metodos de la interfaz
    //si la tv está encendida, muestre el mensaje “La TV se apagará en 10s”.
    @Override
    public void apagar() {
        if (this.encendido) {
            System.out.println("La TV se apagara en 10 segundos.");
            this.encendido = false;
        }
    }

    // si la tv no está encendida, se encienda y muestre el canal actual.
    @Override
    public void encender() {
        if (!this.encendido) {
            this.setEncendido(true);
            System.out.println("TV encendida.");
            System.out.println("Canal actual: " + this.canal);
        }
    }

    //si la tv está encendida, se decrementa en 1 el valor del volumen y muestra el volumen actual.
    @Override
    public void bajarVolumen() {
        if (this.encendido) {
            this.volumen--;
            System.out.println("Volumen: " + this.volumen);
        }
    }

    //si la tv está encendida, se incrementa en 1 el valor del volumen y muestra el volumen actual.
    @Override
    public void subirVolumen() {
        if (this.encendido) {
            this.volumen++;
            System.out.println("Volumen: " + this.volumen);
        }
    }

    //si la tv está encendida, le asigna al atributo canal el valor pasado por parámetro y muestra por pantalla el canal actual.
    @Override
    public void cambiarCanal(float canal) {
        if (this.encendido) {
            this.canal = (int) canal;
            System.out.println("Canal: " + this.canal);
        }
    }

    //Getters y setters
    public boolean isEncendido() {
        return encendido;
    }

    public void setEncendido(boolean encendido) {
        this.encendido = encendido;
    }

    public int getCanal() {
        return canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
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
        System.out.println("Canal: " + this.canal);
        System.out.println("Volumen: " + this.volumen);

    }
}
