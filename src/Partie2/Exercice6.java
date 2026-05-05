package Partie2;
import java.util.Scanner;

public class Exercice6 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        int[] t = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("t[" + i + "] = ");
            t[i] = sc.nextInt();
        }

        System.out.print("Nombre à rechercher : ");
        int x = sc.nextInt();
        boolean trouve = false;

        for (int i = 0; i < 10; i++) {
            if (t[i] == x) {
                System.out.println("Trouvé à la position : " + i);
                trouve = true;
            }
            if(!trouve) {
            	System.out.println("Nombre non trouve");
        }
	}
 }
}
	

     
	


