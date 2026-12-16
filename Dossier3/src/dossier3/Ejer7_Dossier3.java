/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejer7_Dossier3 {
/*
Práctica 7: Crear un programa con un tipo enumerado para las estaciones y mostrar en
pantalla el dato enumerado correspondiente a la actual estación.
    */
    public enum Estaciones{INVIERNO, PRIMAVERA, VERANO, OTOÑO};
    public static void main(String[] args) {
        Estaciones estacionActual = Estaciones.OTOÑO;
        System.out.println("Estamos en " + estacionActual);
    }
}
