/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproangelrodriguez;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejercicio5 {
/*
 Se quiere emular el procedimiento de:  “barajar”   un mazo de cartas
para que no sea muy grande se va a contemplar únicamente el caso de las copas:
[ "AsCopas", "2Copas", "3Copas", "4Copas", "5Copas", "6Copas", "7Copas", "SotaCopas", 
"CaballoCopas", "ReyCopas" ]
Lo anterior está conformado como un array El objetivo es conseguir que ese array quede “barajado” 
Se propone ir pasando por cada posición del array ( observar que es de 10 posiciones  de 0 a 9  Así 
que primero pasas por la posición 0, luego la 1, …, 9)  e intercambiar el contenido de esa posición  
con el contenido de una posición aleatoria del array. Así por ejemplo, en la primera iteración, la 
posición  inicial es: 0  y calculas una posición aleatoria del array. Supongamos que ha salido: 7 
entonces se debe intercambiar lo que está en la posición 0 con lo de la posición 7.  “AsCopas” con 
“SotaCopas”:
[ "SotaCopas", "2Copas", "3Copas", "4Copas", "5Copas", "6Copas", "7Copas", "AsCopas", 
"CaballoCopas", "ReyCopas" ]
En la segunda iteración del recorrido del array, corresponde estar en la posición 1, pongamos que el 
aleatorio generado es: 9 entonces corresponde intercambiar las posiciones 1 y 9 quedando el array:
[ "SotaCopas", "ReyCopas", "3Copas", "4Copas", "5Copas", "6Copas", "7Copas", "AsCopas", 
"CaballoCopas",  "2Copas"]
y así sucesivamente hasta hacer las 10 iteraciones correspondientes de recorrer el array
Para ir viendo como va mezclando se pide que en cada iteración se muestre el array en ese 
momento. Para eso se usará un método: arrayToString()  que recibe un array y devuelve una String
De esa forma podríamos ver el array con algo parecido a:
System.out.println( arrayToString(arrayCopas) ) ;  // donde arrayCopas sería el nombre del array
    */  
    public static void main(String[] args) {
        String array[] = new String[10];
        array[0] = "AsCopas";
        array[1] = "2Copas";
        array[2] = "3Copas";
        array[3] = "4Copas";
        array[4] = "5Copas";
        array[5] = "6Copas";
        array[6] = "7Copas";
        array[7] = "SotaCopas";
        array[8] = "CaballoCopas";
        array[9] = "ReyCopas";
        
        for (int i = 0; i < array.length; i++) {
            int aleatorio = (int) (Math.random()*10);
            String auxiliar = array[i];
            array[i] = array[aleatorio];
            array[aleatorio] = auxiliar;
            for (int j = 0; j < array.length; j++) {
                System.out.println(array[j]);
                
                
            }
            System.out.println("--------------------");
        }
        
    }
}
