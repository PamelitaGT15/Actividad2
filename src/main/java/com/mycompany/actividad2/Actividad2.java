/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad2;

import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Ususq
 */
public class Actividad2 {
    
    // Método que recibe un array de calificaciones y devuelve el promedio
public static double calcularPromedio(double[] calificaciones) {
    double suma = 0;

    // Sumamos las 5 calificaciones
    suma = calificaciones[0] + calificaciones[1] + calificaciones[2] 
         + calificaciones[3] + calificaciones[4];

    // Sacamos promedio dividiendo entre 5
    double promedio = suma / 5;

    return promedio; // devolvemos el resultado
}

    
public static char rangoPromedio(double promedio) {
    if (promedio <= 50){
        return 'F';
    } else if (promedio > 50 && promedio <= 60){
        return 'E';
    } else if (promedio > 60 && promedio <= 70){
        return 'D';
    } else if (promedio > 70 && promedio <= 80){
        return 'C';
    } else if (promedio > 80 && promedio <= 90){
        return 'B';
    } else if (promedio > 90 && promedio <= 100){
        return 'A';
    }
    return 'X';
}

public static void formato(String nombre, char rangoPromedio, double[] calificaciones, double promedio) {
    System.out.println("Nombre del estudiante: " + nombre);
    System.out.println("Calificacion 1: " + calificaciones[0]);
    System.out.println("Calificacion 2: " + calificaciones[1]);
    System.out.println("Calificacion 3: " + calificaciones[2]);
    System.out.println("Calificacion 4: " + calificaciones[3]);
    System.out.println("Calificacion 5: " + calificaciones[4]);
    System.out.println("Promedio: " + promedio);
    System.out.println("Calificacion final: " + rangoPromedio);
}


    public static void main(String[] args) {
        System.out.println("Bienvenido.");
        System.out.println("Este programa corresponde a la actividad 2.");
        System.out.println("Autora: Pamela Gonzalez");
        
        //Nombre del participante
        Scanner input = new Scanner(System.in);
        String nombre;
        System.out.println("Indica tu nombre: ");
        nombre = input.nextLine();
       
        
        //Crear array de 5 elementos
        double[] calificaciones = new double[5];
        
        //Calificaciones al usuario
        System.out.print("Indica calificacion 1: ");
        calificaciones[0] = input.nextDouble();
        System.out.print("Indica calificacion 2: ");
        calificaciones[1] = input.nextDouble();
        System.out.print("Indica calificacion 3: ");
        calificaciones[2] = input.nextDouble();
        System.out.print("Indica calificacion 4: ");
        calificaciones[3] = input.nextDouble();
        System.out.print("Indica calificacion 5: ");
        calificaciones[4] = input.nextDouble();
        
        // Uso de métodos
        // Promedio
        double promedioFinal = calcularPromedio(calificaciones);
        
        // Rango
        char rango = rangoPromedio(promedioFinal);
        
        // Formato
        formato(nombre, rango, calificaciones, promedioFinal);

    }
}
