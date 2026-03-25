package Partie1;
import java.util.Scanner;

public class Exercice1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try(Scanner sc = new Scanner(System.in)){

	        System.out.print("Entrer un nombre : ");
	        int n = sc.nextInt();

	        if (n > 0) {
	            System.out.println("Positif");
	        } else if (n < 0) {
	            System.out.println("Négatif");
	        } else {
	            System.out.println("Nul");
	        }
	       
	    }
	 }
	}
//new


