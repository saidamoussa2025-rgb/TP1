package Partie1;
import java.util.Scanner;

public class Exercice2 {
	public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

        System.out.print("Entrer a : ");
        int a = sc.nextInt();

        System.out.print("Entrer b : ");
        int b = sc.nextInt();

        System.out.print("Entrer c : ");
        int c = sc.nextInt();

        int max = a;

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        System.out.println("Le plus grand est : " + max);
    }
	}
}
//
	


