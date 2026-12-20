import java.util.Scanner;

public class Stock {
	public static void main(String[]args) {
		Scanner clavier = new Scanner(System.in);
		System.out.print("Stock de départ : ");
		int stock = clavier.nextInt();
		System.out.print("Commande par jour : ");
		int commande = clavier.nextInt();
		int jour = 0;

		while (stock >= commande) {
			stock = stock - commande;
			jour = jour + 1;
			System.out.println("Jour " + jour + " : stock restant = " + stock);
		}
		System.out.println("Stock insuffisant après " + jour + " jours.");
	}
}
