public class Variables {
	public static void main(String[] args) {
		int semaine = 4;
		double moyenne = 12.5;
		String prenom = "Lenkane";
		boolean motive = true;
		int heures = 10;
		int total = heures * semaine;
		
		System.out.println(prenom);
		semaine = semaine + 1;
		System.out.println("Semaine : " + semaine);
		System.out.println("Moyenne : " + moyenne);
		System.out.println("Motivé : " + motive);
		total = heures * semaine;
		System.out.println("Heures travaillées : " + total);
	}
}
