/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;
import java.util.Random;


/**
 *
 * @author rocio
 */
public class Ejercicio1 {

public static void main(String[] args) {
      
        final int COUNT = 500;
        final int MIN_VALUE = 10;
        final int MAX_VALUE = 1000;
        

        int sum = 0;
        int[] numbers = new int[COUNT];
        
        Random random = new Random();
        
        
        System.out.println("Generando " + COUNT + " números random entre " + 
                          MIN_VALUE + " y " + MAX_VALUE + "...");
        
        for (int i = 0; i < COUNT; i++) {
            
            numbers[i] = random.nextInt(MAX_VALUE - MIN_VALUE + 1) + MIN_VALUE;
            sum += numbers[i];
        }
        
        double average = (double) sum / COUNT;
        
        System.out.println("\nResultados:");
        System.out.println("Suma de todos los numeros: " + sum);
        System.out.println("Promedio: " + String.format("%.2f", average));
        
    }
}

