import java.util.Scanner;

public class Menu {
	public static void main(String[] args) {
		Scanner clavier = new Scanner(System.in);

		System.out.println("== MENU ==");
		System.out.println("1. Carré d'un nombre");
		System.out.println("2. Moyenne de deux notes");
		System.out.println("3. Vérifier une note");
		System.out.print("Ton choix : ");
		int choix = clavier.nextInt();

		if (choix == 1) {
			System.out.print("Nombre : ");
			int nombre = clavier.nextInt();
			int carre = nombre * nombre;
			System.out.println("Le carré de " + nombre + " est " + carre);
		}
		else if (choix ==2) {
			System.out.print("Première note : ");
			double note1 = clavier.nextDouble();
			System.out.print("Deuxième note : ");
			double note2 = clavier.nextDouble();
			double moyenne = (note1 + note2) / 2 ;
			System.out.println("La moyenne de " + note1 + " et " + note2 + " est : " + moyenne + ".");
		}
		else if (choix == 3) {
			System.out.print("Note à vérifier : ");
			int note = clavier.nextInt();
			if (note >= 0 && note <= 20) {
				System.out.println("Note valide.");
			} else {
				System.out.println("Note impossible.");
			}
		}
		else {
			System.out.println("Choix non reconnu, relancer programme pour nouvelle saisie.");
		}
	}
}
