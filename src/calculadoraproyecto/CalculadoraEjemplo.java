/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package calculadoraproyecto;

/**
 * La clase CalculadoraEjemplo permite hacer operaciones
 * como suma, resta, multiplicación y división.
 * 
 * @author Daniel
 * @version 1.0
 * @since 2026
 * @see <a href="https://docs.oracle.com/en/java/">Java Documentation</a>
 */
public class CalculadoraEjemplo {
     /** Primer operando */
    private double operando1;

    /** Segundo operando */
    private double operando2;

    /** Resultado de la operación */
    private double resultado;

    /**
     * Constructor de la clase CalculadoraEjemplo.
     * 
     * @param operando1 Primer valor
     * @param operando2 Segundo valor
     */
    public CalculadoraEjemplo(double operando1, double operando2) {
        this.operando1 = operando1;
        this.operando2 = operando2;
    }

    /**
     * Realiza la suma de los operandos.
     * 
     * @param operando1 Primer valor
     * @param operando2 Segundo valor
     * @return Resultado de la suma
     */
    public double suma(double operando1, double operando2) {
        resultado = operando1 + operando2;
        return resultado;
    }

    /**
     * Realiza la resta de los operandos.
     * 
     * @param operando1 Primer valor
     * @param operando2 Segundo valor
     * @return Resultado de la resta
     */
    public double resta(double operando1, double operando2) {
        resultado = operando1 - operando2;
        return resultado;
    }

    /**
     * Realiza la multiplicación de los operandos.
     * 
     * @param operando1 Primer valor
     * @param operando2 Segundo valor
     * @return Resultado de la multiplicación
     */
    public double multiplicacion(double operando1, double operando2) {
        resultado = operando1 * operando2;
        return resultado;
    }

    /**
     * Realiza la división de los operandos.
     * 
     * @param operando1 Primer valor
     * @param operando2 Segundo valor
     * @return Resultado de la división
     * @throws ArithmeticException Si el divisor es cero
     */
    public double division(double operando1, double operando2) {
        if (operando2 == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        resultado = operando1 / operando2;
        return resultado;
    }
}
