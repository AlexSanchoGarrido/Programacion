/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio6t6;

/**
 *
 * @author Alexis Sancho
 * @since 16 dic 2026
 */
public class Libro implements Transformable {

    private String titulo;
    private String autor;
    private String genero;

    //Constructor por defecto
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.genero = "";
    }

    //Constructor parametrizado
    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
    }

    //Metodos de la interfaz
    //Devuelve una cadena resultado de concatenar todas las cadenas de un objeto separadas con el carácter ‘#’.
    @Override
    public String concatenarTodo() {
        return this.titulo + "#" + this.autor + "#" + this.genero;
    }

    //Devuelve una cadena resultado de concatenar las iniciales de todas las cadenas de un objeto.
    @Override
    public String getIniciales() {
        return "" + this.titulo.charAt(0) + this.autor.charAt(0) + this.genero.charAt(0);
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
        String cadenaMasLarga = this.titulo;
        if (this.titulo.length() < this.autor.length()) {
            cadenaMasLarga = this.autor;
        }
        if (this.autor.length() < this.genero.length()) {
            cadenaMasLarga = this.genero;
        }
        return cadenaMasLarga;
    }

    //Recibe una cadena por parámetros. Devuelve true si el objeto tiene una cadena con ese valor y false en caso contrario.
    @Override
    public boolean buscarCadena(String cad) {
        return cad.equals(this.titulo) || cad.equals(this.autor) || cad.equals(this.genero);
    }

    //Getters y setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    //mostrar() y toString()
    public void mostrar() {
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Titulo: " + this.autor);
        System.out.println("Titulo: " + this.genero);
    }
}
