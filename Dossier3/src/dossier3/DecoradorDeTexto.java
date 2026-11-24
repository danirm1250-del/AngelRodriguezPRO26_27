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
public class DecoradorDeTexto {
    /*
Decorador de textos:
    El usuario introduce un texto y se lo muestras "decorado"
    
    Si pone "hola", se mostrará:
    ******
    *hola*
    ******
     */
    
    
    public static String decorador(String textoADecorar){
       int longitudTexto = textoADecorar.length();

        String asteriscos = "";
        for (int i = 0; i < longitudTexto + 2; i++) {
            asteriscos += "*";
        }
        String resultante="";
        resultante += asteriscos + "\n";
        
        
        resultante += "*" + textoADecorar + "*"+"\n";
        resultante += asteriscos;
        return resultante;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un texto a decorar");
        String textoUser = sc.nextLine();

        
        System.out.println(decorador(textoUser));
    }
}
