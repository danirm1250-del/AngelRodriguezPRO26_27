/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejer12_Dossier3 {
/*
Práctica 12: Crear un programa que genere 20 números aleatorios enteros entre 1 y 100.
Este array una vez se hay rellenado no se puede modificar. Crear un segundo array donde se
almacenará una copia de los 5 números más pequeños del primer array. Mostrar en pantalla
el contenido del array de 20 números y mostrar cuáles son los 5 números más pequeños
    */ 
        public static int[] mostrarArray(int array[]){
            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i]);
                
            }
            return array;
        }
    
        public static void main(String[] args) {
        int miArray[] = {3, 10, 1, 7, 20, 15, 2};
       

        System.out.println( mostrarArray(miArray));
        int indiceMinimo=0;
        for (int i = 0; i < miArray.length; i++) {
            int indiceCandidato = i;
            if( miArray[indiceMinimo] > miArray[indiceCandidato]){
                indiceMinimo = indiceCandidato;
            }
            
        }
        System.out.println("el índice del minimo es: " + indiceMinimo);
        
        int aux = miArray[0];
        miArray[0] = miArray[indiceMinimo];
        miArray[indiceMinimo]= aux;
        
        System.out.println( mostrarArray(miArray));
    }

}
