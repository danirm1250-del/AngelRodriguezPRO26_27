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
public class Palindromos {
/*
Crear una función de diga si un texto es un palíndromo o no
    */ 
/**
 * La función obtiene el texto del usuario, lo convierte todo a minúsculas por
 * si hay alguna mayúscula. Luego, invierte el textoN (texto Normal) y lo guarda
 * en la variable textoI (texto Invertido). Ahora, compara ambos textos y si son
 * iguales, la validez se convierte a 'true', es decir, si es un palíndromo. 
 * Y si no son iguales, devuelve 'false' en la variable 'validez', es decir,
 * que no es un palíndromo.
* @param textoN
 * @return devuelve la validez del texto, si es true significa 
 * que es un palíndromo. Si es false, no lo es.
 */
    public static boolean palindromo(String textoN){
        textoN = textoN.toLowerCase();
        String textoI = "";
        for (int i = 0; i <= textoN.length()-1; i++) {
            textoI = textoN.charAt(i) + textoI;
        }
        boolean validez = false;
        if (textoN.equals(textoI)){
           validez = true;
      
        
        }
         return  validez;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un texto para comprobar si es palíndromo");
        String text = sc.nextLine();
        //String text = "Ana";
        
        boolean resultado = palindromo(text);
        if (resultado == true){
            System.out.println(String.format("Tu texto %s es un palindromo", text));
        }else{
            System.out.println(String.format("Tu texto %s no es un palindromo", text));
        }
    }
}
