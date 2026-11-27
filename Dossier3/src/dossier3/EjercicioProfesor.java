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
public class EjercicioProfesor {
/*
Hacer una función en la que el usuario nos diga que tabla de multiplicar quiere
    visualizar y devolverla completa en un String. Adicionalmente, controlar que
    no pidan una tabla que supere a la del 10
    */    
    public static String tablaMultiplicar(int numero){
       String respuesta = ""; 
        for (int i = 1; i <= 10; i++) {
            respuesta = respuesta + numero + " x " + i + " = " + numero*i + "\n";
        }
        return respuesta;
    }
    
    public static void main(String[] args) {
        int numTabla;
        do{
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero entre el 1 y el 10 \n para mostrarte su tabla de multiplicar");
        numTabla = sc.nextInt(); sc.nextLine();
        }while(numTabla > 10 || numTabla <1);
        
        String respuesta = tablaMultiplicar(numTabla);
        System.out.println(respuesta);
    }
}
