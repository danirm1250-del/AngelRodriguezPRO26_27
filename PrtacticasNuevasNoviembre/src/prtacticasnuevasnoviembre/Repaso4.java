/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prtacticasnuevasnoviembre;

import java.util.Scanner;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Repaso4 {
/*
Tenga un método mcd(int a, int b) que calcule y devuelva el máximo común divisor
de dos enteros positivos. Tenga un método mcm(int a, int b) que utilice mcd(a, b)
para calcular y devolver el mínimo común múltiplo ((a * b) / mcd(a, b)).   
En main, pida dos números enteros positivos por teclado y muestre tanto su M.C.D.
como su m.c.m. llamando a los métodos.
    */  
    /**
     * Esta función calcula el máximo común divisor de 2 números. Mientras
     * que el resto no sea 0, el bucle seguirá reemplazando los datos, o mejor
     * dicho, simplificando los datos originales hasta obtener el M.C.D
     * @param a
     * @param b
     * @return Devuelve el último número b, que cumple con que el resto sea 0
     * que se transforma a 'a' por que le queda un paso para que a b se le asigne el 0
     */
    public static int mcd(int a, int b){
        while(b != 0){
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }
    /**
     * Esta función, funciona a partir del M.C.D. Simplemente, realiza la fórmula
     * para calcular el mínimo común múltiplo a partir del MCD.
     * @param a
     * @param b
     * @param mcd
     * @return Devuelve el resultado de la fórmula
     */
    public static int mcm(int a, int b, int mcd){ 
        return (a * b)/mcd(a, b);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a calcular el m.c.m y el M.C.D de 2 numeros que introduzcas");
        System.out.println("Introduce el primer numero");
        int num1 = sc.nextInt();
        System.out.println("Introduce el segundo numero");
        int num2 = sc.nextInt();
        
        int maximo = mcd(num1, num2);
        int minimo = mcm(num1, num2, maximo);
        
        System.out.println(String.format("El M.C.D de %d y %d es: %d.",num1, num2, maximo));
        System.out.println(String.format("El m.c.m de %d y %d es: %d.", num1, num2, minimo));
        
    }
}
