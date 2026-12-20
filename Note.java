import java.util.Scanner;

public class Note {
	public static void main(String[] args) {
		Scanner clavier = new Scanner(System.in);

		System.out.print("Ta note sur 20 : ");
		int note = clavier.nextInt();

		if (note >= 16) {
			System.out.println("Module validé avec mention.");
		} else if (note >= 10) {
			System.out.println("Module validé.");
		} else {
			System.out.println("Module à repasser.");
		}
	}
}
