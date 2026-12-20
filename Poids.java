import java.util.Scanner;

public class Poids {
	public static void main(String[]args) {
		Scanner clavier = new Scanner(System.in);
		System.out.print("Nombre de colis : ");
		int colis = clavier.nextInt();
		double total = 0;

		while (colis <= 0 ){
			System.out.print("Saisie invalide, veuillez indiquer un nombre de colis : ");
			colis = clavier.nextInt();
		}
		for (int i = 1; i <= colis; i = i+1 ){
			System.out.print("Poids du colis n°" + i + " (kg) : ");
			double poids = clavier.nextDouble();
			total = total + poids;
		}
		double moyenne = total / colis;
		System.out.println("Poids total : " + total + " kg");
		System.out.println("Poids moyen : " + moyenne + " kg");
	}
}
