/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject17;

/**
 *
 * @author user
 */
public class Mavenproject17 {
     public static double calcularelpromediodenotas(double nota1, double nota2, double nota3) {
     double promedio = ( nota1 + nota2 + nota3 )/3 ;
     return promedio;
     }

    public static void main(String[] args) {
        double resultadodelpromedio = calcularelpromediodenotas(7,6,5);
        System.out.println( "El resultado obtenido del promedio es de :" + resultadodelpromedio);
        
    }
}
