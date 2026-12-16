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
public class Ejer10_Dossier3 {
/*
Práctica 10: Hacer un programa que primero solicita la cantidad de números que se van a
introducir. Después de haberlos introducido muestra la media y los números que se han
introducido
    */    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos numeros vas a introducir?");
        int sizeArray = sc.nextInt();
        int array[] = new int[sizeArray];
        int sumaTotal = 0;
        
        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un numero");
            array[i] = sc.nextInt();
            sumaTotal += array[i];
            
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println(String.format("En la posicion %d se introdujo %d",i, array[i]));
            
        }
        double media = (double) sumaTotal/sizeArray;
        System.out.println("La media de todos ellos es de: " + media);
    }
}
