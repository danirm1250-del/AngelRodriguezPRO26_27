/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Dossier3 {
    public static int suma(int num1, int num2){
        return num1+num2;
    }
    
    public static void main(String[] args) {
        System.out.println("la suma de dos numeros");
        int resultado = suma(4, 7);
        String mensaje = String.format("la suma de: %d y %d es: %d", 4, 7, resultado);
        System.out.println(mensaje);
    }
    
}
