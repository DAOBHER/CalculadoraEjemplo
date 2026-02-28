/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadoraproyecto;

/**
 *
 * @author uSer
 */
public class CalculadoraProyecto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        CalculadoraEjemplo calc = new CalculadoraEjemplo(30, 8);

        System.out.println("Suma: " + calc.suma(10, 5));
        System.out.println("Resta: " + calc.resta(10, 5));
        System.out.println("Multiplicacion: " + calc.multiplicacion(10, 5));
        System.out.println("Division: " + calc.division(10, 5));
        System.out.println("Fin de las operaciones");
    }
    
}
