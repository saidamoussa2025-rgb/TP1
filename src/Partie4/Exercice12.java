package Partie4;
import java.util.Scanner;
public class Exercice12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(Scanner sc = new Scanner(System.in)){

        System.out.print("Entrer une chaîne : ");
        String s = sc.nextLine();

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' || c == 'y') {
                count++;
            }
        }

        System.out.println("Nombre de voyelles = " + count);
    }

	}

}
//