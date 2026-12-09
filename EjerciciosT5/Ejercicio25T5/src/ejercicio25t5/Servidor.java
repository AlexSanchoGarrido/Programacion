/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25t5;
//Comentario para subida
/**
 *
 * @author Alexis Sancho
 * @since 2 dic 2026
 */

/*La subclase Servidor contiene los siguientes atributos: tamanio del monitor,
modelo de teclado y modelo de ratón.*/
public class Servidor extends Ordenador {

    private float tamanioMonitor; //En pulgadas
    private String modeloTeclado;
    private String modeloRaton;

    //Constructor por defecto
    public Servidor() {
        super();
        this.tamanioMonitor = 0f;
        this.modeloTeclado = "";
        this.modeloRaton = "";
    }

    //Constructor parametrizado
    public Servidor(int cantidadRAM, int capacidadHDD, String modeloCPU, String modeloGPU, float precio, float tamanioMonitor,
            String modeloTeclado, String modeloRaton) {
        super(cantidadRAM, capacidadHDD, modeloCPU, modeloGPU, precio);
        this.tamanioMonitor = tamanioMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }

    //Getters y setters
    public float getTamanioMonitor() {
        return tamanioMonitor;
    }

    public String getModeloTeclado() {
        return modeloTeclado;
    }

    public String getModeloRaton() {
        return modeloRaton;
    }

    public void setTamanioMonitor(float tamanioMonitor) {
        this.tamanioMonitor = tamanioMonitor;
    }

    public void setModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }

    public void setModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }

    //mostrar() y toString()
    @Override
    public void mostrar(){
        super.mostrar();
        System.out.println("Tamanio de Monitor: "+this.tamanioMonitor);
        System.out.println("Modelo de Teclado: "+this.modeloTeclado);
        System.out.println("Modelo de Raton: "+this.modeloRaton);
    }
    
    @Override
    public String toString(){
        return super.toString() +", Tamanio de Monitor: "+this.tamanioMonitor+", Modelo de Teclado: "+this.modeloTeclado+
                ", Modelo de Raton: "+this.modeloRaton;
    }
}
