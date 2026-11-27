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
public class Ejer4_Dossier3 {

    /*
Práctica 4 Crear un método llamado numeroValido(). El usuario debe introducir un
número entre 20 y 50 y ser múltiplo de 3. El main() del programa:
public static void main(String[] args) {
int num;
Scanner cin = new Scanner(System.in);
do{
System.out.println(“Introducir un número: “);
num = cin.nextInt();
}while( !numeroValido(num) );
System.out.println(“El número cumple los requisitos. Se puede continuar”);
}
     */
    /**
     * La función verifica que el número cumpla con las condiciones: que sea
     * múltiplo de 3 y que este entre el 20 y el 50
     * 
     * @param numero
     * @return un boolean que diga si cumple las condiciones
     */
    public static boolean numeroValido(int numero){
        boolean validez = false;
        if (numero % 3 == 0 && numero >= 20 && numero <= 50)
            validez = true;
        return validez;
        
    }
        
    
    public static void main(String[] args) {
        int num;
        Scanner cin = new Scanner(System.in);
        do {
            System.out.println(
            "Introducir un número: ");
        num = cin.nextInt();
        } while (!numeroValido(num));
        System.out.println(
        "El número cumple los requisitos.Se puede continuar"
        );
    
}
}
