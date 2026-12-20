import java.util.Scanner;

public class Saisie {
	public static void main(String[]args) {
		Scanner clavier = new Scanner(System.in);
		
		System.out.print("Quantité à commander (1 à 100) : ");
		int qte = clavier.nextInt();

		while (qte <= 0 || qte > 100) {
			System.out.println("Quantité invalide.");
			System.out.print("Quantité à commander (1 à 100) : ");
			qte = clavier.nextInt();
		} 
		System.out.println("Quantité enregistrée : " + qte);
		
	}
}
