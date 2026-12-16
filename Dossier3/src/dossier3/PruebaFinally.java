/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class PruebaFinally {

    public static void main(String[] args) {
        int a = 10, b = 0, c;
        try {
            c = a / b;
            System.out.println("Resultado: " + c);
            return; // termina con éxito
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir por cero.");
            return; // termina con fracaso
        } finally {
            System.out.println("No olvidar ser educado: ¡hasta pronto!");
        }
    }
}
