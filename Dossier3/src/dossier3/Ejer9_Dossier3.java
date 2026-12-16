/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

import java.util.Random;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejer9_Dossier3 {
/*
Práctica 9: Crear un programa que guarde en un array 10 números aleatorios entre 1 y 99
que sean pares. Luego mostrar en pantalla los 10 números, así como el máximo y el mínimo
de esos 10 números y las respectivas posiciones que ocupan en el array
    */    
    public static void main(String[] args) {
        final int SIZEARRAY = 10; //está en mayús porque es una constante
        int[] array = new int[SIZEARRAY];
        
        for (int i = 0; i < 10; i++) {
            int numAlPar = 0;
            do{
                numAlPar = (int) (Math.random() * (99 - 1) + 1) + 1;   
            }while(numAlPar % 2 != 0);
            array[i] = numAlPar;
        }
        int maximo = array[0];
        int minimo = array[0];
        int indiceMax = 0;
        int indiceMin = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] > maximo){
                maximo = array[i];
                indiceMax = i;
            }else if(array[i] < minimo){
                minimo = array[i];
                indiceMin = i;
            }
            System.out.println(String.format("En la posicion %d se encuentra el valor: %2d",i, array[i]));
        }
        System.out.println("El valor maximo es: " + maximo + " que se encuentra en la posicion " + indiceMax);
        System.out.println("El valor minimo es: " + minimo + " que se encuentra en la posicion " + indiceMin);
    }
}
