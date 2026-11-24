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
public class PrácticarFunciones {
/*
Generar un programa que el usuarios elija si quiere:
multiplicar, sumar, restar y dividir
luego se introducen los dos números y se le muestre
el resultado
Se requiere el uso de las funciones: suma, producto, resta, division
    */    
    public static int suma(int num1, int num2){
        return num1 + num2;
    }
    public static int producto(int num1, int num2){
        return num1 * num2;
    }
    public static int resta(int num1, int num2){
        return num1 - num2;
    }
    public static int division(int num1 , int num2){
        return num1 / num2;
    }
    
    public static void main(String[] args) {
        System.out.println("MENÚ (Introduce un número según la operación que desees hacer):");
        System.out.println("1- Suma \n 2- Multiplicación \n 3- Resta \n 4- División");
        
        Scanner sc = new Scanner(System.in);
        int eleccion = sc.nextInt();
        
        System.out.println("Dame el primer operador");
        int numUser1 = sc.nextInt();
        System.out.println("Dame el segundo operador");
        int numUser2 = sc.nextInt();
        
        int resultado = 0;
        switch(eleccion){
            case 1: 
                resultado = suma(numUser1, numUser2);break;     
            case 2:
                resultado = producto(numUser1, numUser2); break;
            case 3:
                resultado = resta(numUser1, numUser2); break;
            case 4:
                resultado = division(numUser1, numUser2);
        }
        System.out.println("El resultado de tu operación es: " + resultado);
    }
}
