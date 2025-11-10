

import java.util.Scanner;

public class Exercice11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Saisie de l'argument ou du mot
        System.out.print("Entrez un argument : ");
        String ligne = sc.nextLine();

        // Découpage de la ligne en mots
        String[] mots = ligne.split(" ");

        // Affichage en ordre inverse
        System.out.println("\nArguments en ordre inverse :");
        for (int i = mots.length - 1; i >= 0; i--) {
            System.out.print(mots[i] + " ");
        }

        // Affichage des mots eux-mêmes inversés
        System.out.println("\n\nArguments inversés caractère par caractère :");
        for (int i = mots.length - 1; i >= 0; i--) {
            String mot = mots[i];
            String inversé = new StringBuilder(mot).reverse().toString(); // plus simple !
            System.out.print(inversé + "");
        }
    }
}
