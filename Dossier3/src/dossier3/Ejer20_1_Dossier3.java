package dossier3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
public class Ejer20_1_Dossier3 {

    public static void main(String[] args) {

        String[] datos = {"10", "abc", "30", "40"};
        int suma = 0;
        for (String d : datos) {
            int n = 0;
            try {
                n = Integer.parseInt(d);
                suma += n;
                System.out.println("Procesado: " + d);
            } catch (NumberFormatException ex) {
                System.out.println("Hubo una excepcion con el dato: " + d);
            }
        }
        System.out.println("Suma total: " + suma);
    }
}
