/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplicationtareajava15;

/**
 *
 * @author ADMINITRADOR 1
 */
import java.util.ArrayList;
public class JavaApplicationTareaJava15 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // crear lista
        ArrayList<Double> notas;
        notas = new ArrayList<>();

        // agregar calificaciones
        notas.add(15.5);
        notas.add(20.0);

        System.out.println("Calificaciones:");

        // recorrer la lista
        for (int i = 0; i < notas.size(); i++) {
            System.out.println("nota " + (i + 1) + ": " + notas.get(i));
        }
    }
}
