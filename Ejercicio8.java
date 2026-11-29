package com.mycompany.ejerciciosdearreglosymatrices;
/**
 * @author Juan Carlos Montalvan Gallegos
 */
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];
        int sumaDiagonal = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese el valor para [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        System.out.print("Elementos de la diagonal principal: ");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (i == j) {
                    System.out.print(matriz[i][j] + " ");
                    sumaDiagonal = sumaDiagonal + matriz[i][j];
                }
            }
        }
        
        System.err.println();
        
        System.out.println("Suma de la diagonal principal: " + sumaDiagonal);

        sc.close();
    }
}