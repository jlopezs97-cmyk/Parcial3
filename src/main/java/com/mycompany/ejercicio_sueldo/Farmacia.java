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
public class Farmacia {
     public static void main(String[] args) {
        Scanner l = new Scanner(System.in);

        // Solicitar el costo del medicamento
        System.out.print("Ingrese el costo del medicamento: ");
        double costo = l.nextDouble();

        double descuento = 0;
        double precioFinal = 0;

        // Validar que el costo sea mayor que cero
        if (costo > 0) {
            descuento = costo * 0.10;
            precioFinal = costo - descuento;

            System.out.println("Descuento aplicado: $" + descuento);
            System.out.println("Precio final con descuento: Q" + precioFinal);
        } else {
            System.out.println("El costo ingresado no es válido. Debe ser mayor que 0.");
        }
    }
}
