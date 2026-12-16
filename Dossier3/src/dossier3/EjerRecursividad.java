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
public class EjerRecursividad {
/*
Que haya un menú. 
    El 1. será apuntar a la persona a la cola
    El 2. es que el médico llama al siguiente en la cola
    */  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] colaPacientes = new String[200];
        System.out.println("Menu \n--------------------- \n1. Apuntarse a la cola \n2. Medico llama al siguiente");
        int opcion = sc.nextInt(); sc.nextLine();
        
        int cola = 0;
        int siguiente = 0;
        switch(opcion){
            case 1: 
                System.out.println("¿Como te llamas?");
                String nombre = sc.nextLine();
                colaPacientes[cola] = nombre;
                cola++;
            break;
            case 2:
        }
    }
    
}
