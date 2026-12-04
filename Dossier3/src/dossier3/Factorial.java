/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

import java.util.Scanner;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Factorial {
/*
    
    */  
    public static int factorial(int num){
        int factorial = 1;
        for (int i = num; i > 1; i--) {
            factorial *= i;
        }
        return factorial;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int numUser = sc.nextInt();
        
        int resultado = factorial(numUser);
        System.out.println("El factorial de " + numUser + " es: " + resultado);
    }
}
