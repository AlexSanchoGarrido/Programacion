/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio3t6;

/**
 *
 * @author Alexis Sancho
 * @since 11 dic 2026
 */
public class Ejercicio3T6 {

    /**
     * @param args the command line arguments
     */
    public static void mostrarDatos(FiguraGeometrica f, String nombre) {
        f.mostrar();
        System.out.print("Area de " + nombre + ": ");
        System.out.println(f.calcularArea());
        System.out.print("Perimetro de " + nombre + ": ");
        System.out.println(f.calcularPerimetro());
        System.out.println("-------------------------");
    }

    public static void mostrarDatos(Triangulo t, String nombre) {
        t.mostrar();
        System.out.print("Area de " + nombre + ": ");
        System.out.println(t.calcularArea());
        System.out.print("Perimetro de " + nombre + ": ");
        System.out.println(t.calcularPerimetro());
        System.out.print("Hipotenusa de " + nombre + ": ");
        System.out.println(t.calcularHipotenusa());
        System.out.println(nombre + " es un triangulo " + t.tipoTriangulo());
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        //Instancio un objeto de la clase Circulo
        Circulo c1 = new Circulo("Rojo", 5f);
        System.out.println("Circulo c1: ");
        mostrarDatos(c1, "c1");

        //Instancio un objeto de la clase Rectangulo
        Rectangulo r1 = new Rectangulo("Azul", 2.5f, 3.5f);
        System.out.println("Rectangulo r1: ");
        mostrarDatos(r1, "r1");

        //Instancio un objeto de la clase Cuadrado
        Cuadrado cu1 = new Cuadrado("Amarillo", 7f);
        System.out.println("Cuadrado cu1: ");
        mostrarDatos(cu1, "cu1");

        //Instancio un objeto de la clase Triangulo Rectangulo que sea Isosceles
        TrianguloRectangulo tr1 = new TrianguloRectangulo("Verde", 4f, 4f); //Triangulo 
        System.out.println("Triangulo Rectangulo tr1: ");
        mostrarDatos(tr1, "tr1");

        //Instancio un objeto de la clase Triangulo Rectangulo que sea Escaleno
        TrianguloRectangulo tr2 = new TrianguloRectangulo("Marron", 4f, 3f); //Triangulo 
        System.out.println("Triangulo Rectangulo tr2: ");
        mostrarDatos(tr2, "tr2");

        //Creo un objeto de la superclase y mediante polimorfismo los instancio como subclases
        //Circulo
        FiguraGeometrica fg1;
        fg1 = new Circulo("Morado", 6.1f);
        System.out.println("Polimorfismo circulo c2");
        mostrarDatos(fg1, "c2");

        //Rectangulo
        fg1 = new Rectangulo("Negro", 2.1f, 4.9f);
        System.out.println("Polimorfismo rectangulo r2");
        mostrarDatos(fg1, "r2");

        //Cuadrado
        fg1 = new Cuadrado("Rosa", 15.6f);
        System.out.println("Polimorfismo cuadrado cu2");
        mostrarDatos(fg1, "cu2");

        //Triangulo rectangulo isosceles
        fg1 = new TrianguloRectangulo("Violeta", 1.8f, 1.8f);
        System.out.println("Polimorfismo triangulo rectangulo tr3");
        mostrarDatos(fg1, "tr3");

        //Triangulo rectangulo escaleno
        fg1 = new TrianguloRectangulo("Gris", 16.2f, 18.2f);
        System.out.println("Polimorfismo triangulo rectangulo tr4");
        mostrarDatos(fg1, "tr4");

    }

}
