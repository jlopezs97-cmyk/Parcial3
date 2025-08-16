/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio_sueldo;
import java.util.Scanner;
/**
 *
 * @author °Jeferson°
 */
public class Sueldos {
    public static void main(String[] args) {
        Scanner le=new Scanner(System.in);
        double sumsuel = 0, unmet = 0, result = 0;//**De claramos la variables *///
        
        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese los sueldos: " + i + ": ");
            double suel = le.nextDouble();
        
        if (suel>= 100 && suel<= 300) {
                System.out.println("Estos son los mepleados que cobran entre 100 a 300;");
            }
        else if (suel >=300 && suel<=500){
            System.out.println("Estos son los mepleados que cobran mas de 300");
        }
         result= sumsuel +suel;
         System.out.println("El total a pagar es:"+result);
        }
    }
}
