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
public class Ejer6_Dossier3 {
/*
Crear un método llamado public static long combinacion(int n, int r) 
que se le pasen dos números y obtenga la combinación de esos dos números. 

Este método debe hacer uso del método factorial ( public static int factorial(int n) )

La fórmula de la combinación es:
combinacion(n,r) = factorial(n) / ( factorial(n-r) * factorial(r)    
    */  
    public static int factorial(int num){
        int factorial = 1;
        for (int i = num; i > 1; i--) {
            factorial *= i;
        }
        return factorial;
    }
    /**
     * La función calcula la 'combinatoria' de los números introducidos, haciendo 
     * uso de la función 'factorial' y la fórmula correspondiente.
     * @param n
     * @param r
     * @return devuelve un 'long' con el valor final de la combinatoria
     */
    public static long combinacion(int n, int r){
       long combinacion= factorial(n) / ( factorial(n-r) * factorial(r));
    return combinacion;
    }
    
    public static void main(String[] args) {
        System.out.println("Introduce un numero");
        Scanner sc = new Scanner(System.in);
        int numN = sc.nextInt();sc.nextLine();
        System.out.println("Introduce otro");
        int numR = sc.nextInt();sc.nextLine();
        if(numN >= numR){
            long resultado = combinacion(numN, numR);
            System.out.println("Tu numero combinado es: " + resultado);
        }else{
            System.out.println("Error: El primer numero debe ser mayor o igual que el segundo");
        }
        
    }
}
