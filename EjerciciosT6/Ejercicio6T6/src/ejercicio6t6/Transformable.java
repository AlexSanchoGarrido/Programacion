/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ejercicio6t6;

/**
 *
 * @author alumno
 */
public interface Transformable {

    //Devuelve una cadena resultado de concatenar todas las cadenas de un objeto separadas con el carácter ‘#’.
    public String concatenarTodo();

    //Devuelve una cadena resultado de concatenar las iniciales de todas las cadenas de un objeto.
    public String getIniciales();

    //Cuenta todas las vocales de todas las cadenas de un objeto y muestra el resultado por pantalla.
    public int contarVocales();

    //Devuelve la cadena mas larga de todas las cadenas de un objeto.
    public String obtenerCadenaMasLarga();

    //Recibe una cadena por parámetros. Devuelve true si el objeto tiene una cadena con ese valor y false en caso contrario.
    public boolean buscarCadena(String cad);
}
