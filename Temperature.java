import java.util.Scanner;

public class Temperature {
	public static void main(String[]args){
		Scanner clavier = new Scanner(System.in);

		System.out.print("Température en degrés : ");
		int degre = clavier.nextInt();

		if (degre < 0) {
			System.out.println("Il gèle.");
		} else if (degre < 15) {
			System.out.println("Il fait frais.");
		} else {
			System.out.println("Il fait bon.");
		}
	}
}
