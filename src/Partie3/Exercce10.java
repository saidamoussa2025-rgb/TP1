package Partie3;

import java.util.Scanner;
public class Exercce10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrice = new int[3][3];
        int[][] transposee = new int[3][3];
        System.out.println("Entrez les éléments de la matrice 3x3 :");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Element [" + i + "][" + j + "] : ");
                matrice[i][j] = scanner.nextInt();
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                transposee[j][i] = matrice[i][j];
            }
        }
        System.out.println("\nMatrice originale :");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrice[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("\nMatrice transposée :");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(transposee[i][j] + "\t");
            }
            System.out.println();
        }
        scanner.close();
    }
}