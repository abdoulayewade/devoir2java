
public class Exercice10 {

	public void afficher() {
		for (int i = 0; i <= 100; i++) {
			if (i % 5 == 0 && i % 7 == 0) {
				System.out.println("fizzbuzz");
			} else if (i % 5 == 0) {
				System.out.println("fizz");
			} else if (i % 7 == 0) {
				System.out.println("buzz");
			} else {
				System.out.println(i);
			}
		}
	}

	public static void main(String[] args) {
		Exercice10 E = new Exercice10();
		E.afficher();
	}

}
