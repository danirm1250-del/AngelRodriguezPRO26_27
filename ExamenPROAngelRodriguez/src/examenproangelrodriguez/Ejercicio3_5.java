/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproangelrodriguez;

import java.util.Scanner;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejercicio3_5 {

    /*
Sabiendo que el 1 de enero de 2026 fue jueves, se quiere saber en qué día de la semana cae un día 
del año dado (el programa debe funcionar para números entre 1 y 365. Si se introduce otro número 
dirá que se debe introducir un número entre 1 y 365 y finaliza).
Así, por ejemplo, para 7 nos dirá: "miércoles", para 13 nos dirá: "martes", para 32 dirá: "domingo", 
para 331 dirá: "viernes" y para 365 dirá: "jueves".
Crear un programa que le solicite al usuario en el método main() un número que represente el día 
del año 2026. Se creará un método llamado diaSemana2026() que recibe ese número como 
parámetro y devuelve el texto correspondiente al día de la semana. Luego, en el main(), se mostrará 
en pantalla el texto devuelto.
Nota: Observar que no se necesita saber para nada el tamaño de cada mes. Nunca se pregunta por 
un mes, se pregunta por un día del año. Fijarse que:
1, 8, 15, 22, 29... es siempre jueves.
2, 9, 16, 23, 30... es siempre viernes.
3, 10, 17, 24, 31... es siempre sábado.
4, 11, 18, 25, 32... es siempre domingo.
... y así nos pasa con todos los 7 días de la semana.
     */
    
    public static String diaSemana2026(int day){
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.print("Introduce un día del año 2026 (1-365): ");
        int dia = sc.nextInt();
        boolean diaValido = dia < 1 && dia > 365;
        
        String resultado = "";
        if(!diaValido){
           System.out.println("Se debe introducir un número entre 1 y 365."); 
        }else{
            resultado = diaSemana2026(dia); 
        }
        
        System.out.println("El día de la semana es: " + resultado);
    }

}
