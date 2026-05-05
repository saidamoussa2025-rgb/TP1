package Partie2;
import java.util.Scanner;
public class Exercice5 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Entrer la taille : ");
        int n = sc.nextInt();

        int[] t = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("t[" + i + "] = ");
            t[i] = sc.nextInt();
        }

        System.out.println("Les éléments du tableau :");

        for (int i = 0; i < n; i++) {
            System.out.println(t[i]);
        }
    }

}
	


