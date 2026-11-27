/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejer3_Dossier3 {        
   
    /**
     * La función dos números enteros positivos y devuelve un número aleatorio
     * que se encuentra en el rango entre esos dos enteros
     * @param limiteInferior
     * @param limiteSuperior
     * @return numero aleatorio entre limiteInferior y limiteSuperior
     */
    
    public static int aleatorio(int limiteInferior, int limiteSuperior){
        double numeroAleatorio = Math.random() * (limiteSuperior - limiteInferior) + limiteInferior;
        return (int)numeroAleatorio;  
    }
    
    public static void main(String[] args) {
        int num;
        do {
            num = aleatorio(25, 45);
            System.out.println(num);
        } while (num != 35);
    }
}

