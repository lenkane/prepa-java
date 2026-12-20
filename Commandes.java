//Je dois avoir une méthode pour comparé stock et demande
//Je dois avoir un Scanner clavier pour saisir stock et demande
//il me faut un accumulateur du nombre de commande
//Il me faut une boucle for pour chaque commande une quantité
//à la fin renvoie la quantité restante.

import java.util.Scanner;

public class Commandes {

	//Je definis ma méthode estDisponible qui renvoie simplement un boolean
	static boolean estDisponible (int stock, int demande) {
		return stock >= demande;
	}

	//Je determine mes variables
	public static void main(String[]args) {
		Scanner clavier = new Scanner(System.in);
		System.out.print("Stock initial : ");
		int stock = clavier.nextInt();
		System.out.print("Nombre de commande : ");
		int commande = clavier.nextInt();
		

	//ma boucle for avec ma condition estDisponible
		for (int i = 1; i <= commande; i = i +1) {
			System.out.print("Quantité commande n°" +i + " : ");
			int demande = clavier.nextInt();
			if (estDisponible (stock, demande)) {
				System.out.println("Commande n°" + i + " acceptée.");
				stock = stock - demande;
			}
			else {
				System.out.println("Commande n°" + i + " refusée : stock insuffisant.");
			}
		}
	System.out.println("Stock final : " + stock);
	}
}
