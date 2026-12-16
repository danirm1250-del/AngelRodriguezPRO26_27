/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prtacticasnuevasnoviembre;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Repaso3 {
/*
Cree un array de 8 números enteros.
Rellene cada posición con un número aleatorio entero entre 10 y 50(ambos inclusive) usando Math.random().
Muestre todos los valores generados en el array y diga 
cuántos de ellos son mayores o iguales que 30
    */  
    public static void main(String[] args) {
        int array[] = new int[8];
        int limiteInf = 10;
        int limiteSup = 50;
        
        int contador = 0;
        for (int i = 0; i < array.length; i++) {
            array[i] = (int) (Math.random() *(limiteSup - limiteInf + 1) + limiteInf);
            System.out.println(String.format("En la posicion %d, el valor es: %d",i, array[i]));
            if(array[i] >= 30){
                contador++;
            }
        }
        System.out.println("La cantidad de valores que son mayores o iguales que 30, es de: " + contador);
        
    }
}
