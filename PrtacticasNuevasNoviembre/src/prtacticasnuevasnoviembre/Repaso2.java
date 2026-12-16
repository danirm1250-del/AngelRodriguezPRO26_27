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
public class Repaso2 {

    /*
Pida al usuario cuántos números quiere introducir (un entero mayor o igual que 2) y cree un array de ese tamaño.
Lea por teclado los números y los guarde en el array.
Recorra el array comparando cada elemento con el siguiente (i e i + 1) 
y muestre cada par de vecinos indicando cuál de los dos es mayor o si son iguales.
Al final, muestre cuántos pares cumplían que el elemento actual era estrictamente mayor que el siguiente.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sizeArray = 0;
        
        do {
            System.out.println("Introduce un entero mayor o igual que 2");
            System.out.println("Ese sera el tamaño de tu array");
            sizeArray = sc.nextInt();
            
        } while (sizeArray < 2);
        int array[] = new int[sizeArray];

        for (int i = 0; i < array.length; i++) { //Guardar los valores en el array
            System.out.println("Introduce el valor de la posicion " + i);
            array[i] = sc.nextInt();
        }
        int vecinosValidos = 0;
        for (int i = 0; i < array.length -1; i++) {
            if (array[i] > array[i + 1]) {
                System.out.println(String.format(
                "Posiciones %d y %d (%2d vs %2d): el actual (%d) es mayor que el siguiente (%d)."
                ,i, i +1, array[i], array[i + 1], array[i], array[i+1]));
                vecinosValidos++;
            } else if (array[i] < array[i + 1]) {
                System.out.println(String.format(
                "Posiciones %d y %d (%2d vs %2d): el actual (%d) es menor que el siguiente (%d)."
                ,i, i +1, array[i], array[i + 1], array[i], array[i+1]));
            }else{
                System.out.println(String.format(
                "Posiciones %d y %d (%d vs %d): son iguales."
                ,i, i +1, array[i], array[i + 1]));
            }
        }
        System.out.println("Cantidad de pares donde el actual es mayor que el siguiente: " + vecinosValidos);
    }
}
