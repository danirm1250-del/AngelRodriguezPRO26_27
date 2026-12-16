/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenproangelrodriguez;

import java.util.Scanner;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejercicio2 {
/*
Construir un programa que al usuario se le pida primero su edad ( un número entero) y luego se le 
solicita su nombre ( una String solicitada mediante el método: nextLine()  de Scanner) Si la persona 
tiene menos de 18 años el programa dirá el nombre y su circunstancia de  menor de edad. Ejemplo: 
el usuario puso como nombre Luis y como edad 17 entonces el programa mostrará:
Luis es menor de edad
Si el usuario pone en lugar de 17 un número desde el 18 hasta 66 ( ambos inclusive), el programa 
dirá:
Luis es un adulto en edad de trabajar
Si el usuario en lugar de lo anterior pone 70:
Luis tiene edad de estar jubilado
Observar que se ha pedido un orden específico a la hora de solicitar la entrada ( primero el número 
de la edad y luego el nombre ) Esto es porque hacerlo de esa forma puede generar un problema que 
que hemos hablado en clase y también explicamos como solucionarlo. Si no se sabe resolver, aún 
puede solicitarse primero el nombre y luego la edad pudiendo puntuar el ejercicio, pero en ese caso 
se puntuará 1pto en lugar de 2
    */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Que edad tienes?");
        int age = sc.nextInt(); sc.nextLine();
        System.out.println("¿Y como te llamas?");
        String name = sc.nextLine();
        
        if(age < 18){
            System.out.println(name + " es menor de edad");
        }else if(age > 66){
            System.out.println(name + " tiene edad de estar jubilado");
        }else
            System.out.println(name + " es un adulto en edad de trabajar");
    }
    
}
