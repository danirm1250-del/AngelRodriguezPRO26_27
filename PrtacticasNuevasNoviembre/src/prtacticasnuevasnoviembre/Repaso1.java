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
public class Repaso1 {
/*
Pida al usuario cuántos números quiere introducir (un entero positivo) y cree un array de ese tamaño.
Lea por teclado cada uno de esos números y los guarde en el array.
Muestre por pantalla todos los elementos guardados junto con su índice.
Calcule y muestre la suma total de los elementos del array, el valor máximo y 
el valor mínimo (indicando en qué posición está cada uno).
    */   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el tamaño que quieres que tenga tu array");
        int sizeArray = sc.nextInt();
        int array[] = new int[sizeArray];
        
        for (int i = 0; i < array.length; i++) {
            System.out.println("Numero a almacenar en la posicion " + i);
            array[i] = sc.nextInt();
        }
        
        int maximo = array[0];
        int minimo = array[0];
        int indiceMax = 0;
        int indiceMin = 0;
        int sumaTotal = 0;
        
        for (int i = 0; i < array.length; i++) {
            System.out.println("Posicion " + i + ": " + array[i]); 
            sumaTotal += array[i];
            
            if(array[i] > maximo){
                maximo = array[i];
                indiceMax = i;
            }else if(array[i] < minimo){
                minimo = array[i];
                indiceMin = i;
            }
            
        }
        System.out.println("La suma total de los valores de tu array es: " +sumaTotal);
        System.out.println("El valor maximo es: " + maximo + " y su posicion es: " + indiceMax);
        System.out.println("El valor minimo es: " + minimo + " y su posicion es: " + indiceMin);
    }
}
