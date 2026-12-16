/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dossier3;

/**
 *
 * @author Ángel Daniel Rodríguez Reyes
 */
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje){
        super(mensaje);
    }
}

public class Ejer21_2_Dossier3 {
    public static int edadEnMeses(int years) throws EdadInvalidaException {
        if(years < 0 || years > 120){
            throw new EdadInvalidaException("La edad introducida esta fuera de un rango de edad corriente");
        }else{
            return years *12;
        }
    }
    public static void main(String[] args) {
        int edad = 21;
        try{
          int edadEnMeses = edadEnMeses(edad);
            System.out.println("Tu edad en meses es de: " +edadEnMeses + " meses");
        }catch(EdadInvalidaException e){
            System.out.println("La edad que introduces es imposible");
        }
    }
}
