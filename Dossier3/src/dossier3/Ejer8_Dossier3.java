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
public class Ejer8_Dossier3 {
/*
Práctica 8: Crear un programa que, mediante un bucle, guarde 10 números en un array
introducidos por el usuario. Luego, también con un bucle, muestre cada uno de esos
números y el índice que le corresponde en el array
    */    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int array[] = new int[10];
        for (int i = 0; i < array.length; i++) {
            System.out.println("Introduce un entero en la posicion " + i);
            array[i] = sc.nextInt();
        }
        for (int i = 0; i < array.length; i++) {
            System.out.println(String.format("En la posicion %d se encuentra almacenado el valor: %2d",i, array[i]));
        }
        
    }
}
