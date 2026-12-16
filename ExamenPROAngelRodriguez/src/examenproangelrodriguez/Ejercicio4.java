/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproangelrodriguez;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejercicio4 {

    /*
Ejercicio 4) (1.5ptos) 
Generador de password: Crear un método llamado: crearClave(int size) que devolverá un String 
con una password del tamaño dado en: size   La password  tiene símbolos le letra mayúsculas, de 
letras minúsculas y números
Nota: Math.random() te genera un número entre 0 y 1 si quieres un número entre 23 y 58 haces la 
fórmula:  (int)(Math.random()*(58 – 23  + 1) + 23  )
El código ascii tiene estos valores mínimos y máximos:
Las minúsculas están entre: 'a' que es 97 y 'z' que es 122.
Las Mayúsculas están entre: 'A' es 65 y 'Z' es 90.
Los dígitos van del 48 al 57: '0' es 48 y '9' es 57
esto significa que:   
System.out.println( (char)50 );    //muestra el dígito: 2
System.out.println( (char)67 );    //muestra la letra: C
Lo cierto es que se puede trabajar directamente con expresiones del tipo:  'a' > 10     
que en este caso daría: true porque 'a' vale 97 pero si prefieres trabajar con números los tienes en 
este enunciado
Se propone que se genere libremente un número entre 0 y 255 y que luego se mire si cumple una de 
las tres condiciones - que sea un número de los que dan una  mayúscula- que sea un número de los que sean una minúscula- que sea un número de los que generan un dígito
Si no lo cumple, repetir hasta que lo cumpla
     */
    public static String crearClave(int size) {
        size = 5;
        int aleatorio = 0;
        String password = "";
        for (int i = 1; i <= size; i++) {
            do {
                aleatorio = (int) (Math.random() * (255 + 1));
            } while (aleatorio < 48 && aleatorio < 122);
            password = (password + (char)aleatorio);
        }
        return password;
    }

    public static void main(String[] args) {
        String pass = crearClave(5);
        System.out.println("La contraseña es: " + pass);  // nos mostrará una contraseña de tamaño 5
    }
}
