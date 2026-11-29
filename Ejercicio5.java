package com.mycompany.ejerciciosdearreglosymatrices;
/**
 * @author Juan Carlos Montalvan Gallegos
 */
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arreglo = new int[12];
        int valor;

        for (int i = 0; i < 12; i++) {
            do {
                System.out.print("Ingrese un número positivo para la posición " + i + ": ");
                valor = sc.nextInt();
                if (valor <= 0) {
                    System.out.println("Error: el número debe ser positivo.");
                }
            } while (valor <= 0);

            arreglo[i] = valor + i;
        }

        System.out.println("Arreglo resultante:");
        for (int i = 0; i < 12; i++) {
            System.out.println("Posición " + i + ": " + arreglo[i]);
        }

        sc.close();
    }
}