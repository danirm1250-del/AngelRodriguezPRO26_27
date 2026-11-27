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
public class Ejer2_Dossier3 {
/*
    Práctica 2: Utilizando el método mcd() creado en la práctica anterior crear un programa
que calcule el mcm. Recordar que: mcm(a,b) = a*b/mcd(a,b)
    */    
    public static int mcd(int num1, int num2){
      while(num2 != 0){
          int resto = num1 % num2;
          num1 = num2;
          num2= resto;
      }  
      return num1;
    }
    //public static int mcm(num1, num2){
        
    }
    /*public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame un numero");
        int num1 = sc.nextInt();
        
        System.out.println("Dame otro numero");
        int num2 = sc.nextInt();
        
        int mcd = mcd(num1, num2);
        
        String solucion = mcm(num1, num2, mcd);*/
    

