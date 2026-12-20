import java.util.Scanner;

public class Etiquettes {
	public static void main(String[]args) {
		Scanner clavier = new Scanner(System.in);
		System.out.print("Nombre de colis : ");
		int colis = clavier.nextInt();

		for (int i = 1; i <= colis; i = i + 1) {
			System.out.println("Colis n°" + i);
		}
		System.out.println("Fin de l'impression : " + colis + " étiquettes.");
	}
}
