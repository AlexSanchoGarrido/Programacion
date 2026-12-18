/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6t6;

/**
 *
 * @author Alexis Sancho
 * @since 18 dic 2026
 */
public class Persona implements Transformable {

    private String nombre;
    private String apellidos;
    private String alias;

    //Constructor por defecto
    public Persona() {
        this.nombre = "";
        this.apellidos = "";
        this.alias = "";
    }

    //Constructor parametrizado
    public Persona(String nombre, String apellidos, String alias) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.alias = alias;
    }
    
    // Metodos de la interfaz
    //Devuelve una cadena resultado de concatenar todas las cadenas de un objeto separadas con el carácter ‘#’.
    @Override
    public String concatenarTodo() {
        return this.nombre + "#" + this.apellidos + "#" + this.alias;
    }

    //Devuelve una cadena resultado de concatenar las iniciales de todas las cadenas de un objeto.
    @Override
    public String getIniciales() {
        return "" + this.nombre.charAt(0) + this.apellidos.charAt(0) + this.alias.charAt(0);
    }

    private boolean esVocal(char v) {
        boolean esVocal = false;
        switch (v) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A':
            case 'E':
            case 'I':
            case 'O':
            case 'U':
                esVocal = true;
        }
        return esVocal;
    }

    //Cuenta todas las vocales de todas las cadenas de un objeto y muestra el resultado por pantalla.
    @Override
    public int contarVocales() {
        int numVocales = 0;
        //Concateno todas las cadenas para evitar hacer tres bucles
        String cadenaTotal = this.concatenarTodo();

        for (int i = 0; i < cadenaTotal.length(); i++) {
            if (esVocal(cadenaTotal.charAt(i))) {
                numVocales++;
            }
        }
        return numVocales;
    }

    //Devuelve la cadena mas larga de todas las cadenas de un objeto.
    @Override
    public String obtenerCadenaMasLarga() {
        String cadenaMasLarga = this.nombre;
        if (this.nombre.length() < this.apellidos.length()) {
            cadenaMasLarga = this.apellidos;
        }
        if (this.apellidos.length() < this.alias.length()) {
            cadenaMasLarga = this.alias;
        }
        return cadenaMasLarga;
    }

    //Recibe una cadena por parámetros. Devuelve true si el objeto tiene una cadena con ese valor y false en caso contrario.
    @Override
    public boolean buscarCadena(String cad) {
        return cad.equals(this.nombre) || cad.equals(this.apellidos) || cad.equals(this.alias);
    }

    //Getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    //mostrar() y toString()
    public void mostrar(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Apellidos: "+this.apellidos);
        System.out.println("Alias: "+this.alias);
    }
}
