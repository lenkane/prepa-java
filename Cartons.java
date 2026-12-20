public class Cartons {

	static int volume(int longueur, int largeur, int hauteur) {
		int resultat = longueur * largeur * hauteur;
		return resultat;
	}
	static int surface(int longueur, int largeur){
		int resultat = longueur * largeur;
		return resultat;
	}

	public static void main(String[]args) {
		int v1 = volume(2, 3, 4);
		System.out.println("Carton A : " + v1 + " dm3");
		int s1 = surface(2, 3);
		System.out.println("Surface au sol du carton A : " + s1 + " dm²");
		int v2 = volume(5, 5, 2);
		System.out.println("Carton B : " + v2 + " dm3");
		System.out.println("Total : " + (v1 + v2) + " dm3");
	}
}
