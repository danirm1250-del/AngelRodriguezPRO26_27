/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproangelrodriguez;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejercicio3 {

    /*
 Se debe crear un método  llamado: cuadradoSumaMenosSumaCuadrados()
El método recibe un número n (número entero positivo ) y devuelve la diferencia ( la  resta ) de 
estas dos expresiones:     ( 1 + 2 + … + n)²   -  ( 1² + 2² +...+n² )
Nota: al ser valores al cuadrado es fácil desbordar, aunque se reciba un número entero en el método 
se debe trabajar con tipos de números más grandes ( en el main que se aporta hay una pista ) . Si no 
se hace hay desbordamiento a partir de n = 305 
Para puntuar, el método debe hacer lo solicitado, recibiendo y devolviendo el tipo de dato apropiado
Así por ejemplo el método para n=10 devuelve 2640.
     */
    /**
     * Esta función recoge el valor del usuario y lo pone de limite en el bucle
     * inicializandose en 1. Recoge el factorial en la variable 'sumaTotal' y en 
     * 'totalARestar' recoge la suma de los cuadrados de todos los numeros hasta
     * el del usuario (es decir, el limite). Por último eleva al cuadrado 'sumaTotal'
     * y le resta el calor de 'totalARestar'.
     * @param num
     * @return Devuelve el resultado de restar a 'sumaTotal' el valor de 'totalARestar'
     */
    public static long cuadradoSumaMenosSumaCuadrados(int num) {
        long sumaTotal = 0;
        long totalARestar = 0;
        for (int i = 1; i <= num; i++) {
            sumaTotal += i;
            totalARestar += (i*i);
        }
        long resultado = (sumaTotal* sumaTotal) - (totalARestar); 
        return resultado;
    }
    

    public static void main(String[] args) {
        int num = 10;
        long resultado = cuadradoSumaMenosSumaCuadrados(num);
        
       
        System.out.println("el resultado es: " + resultado); // debe dar 2640
        num = 4;
        resultado  = cuadradoSumaMenosSumaCuadrados(num);
        System.out.println ("el resultado es: " + resultado); // debe dar 70
    }
    
    
    

    
      
}
