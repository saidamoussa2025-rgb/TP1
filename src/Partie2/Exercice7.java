package Partie2;
import java.util.Scanner;
public class Exercice7 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Entrer N : ");
        int n = sc.nextInt();

        int[] t = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("t[" + i + "] = ");
            t[i] = sc.nextInt();
        }

        int max = t[0];

        for (int i = 1; i < n; i++) {
            if (t[i] > max) {
                max = t[i];
            }
        }

        System.out.println("Le maximum = " + max);
    }

	}


