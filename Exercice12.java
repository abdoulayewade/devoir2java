import java.util.Random;
import java.util.Scanner;

public class Exercice12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // Saisie de la taille du tableau
        System.out.print("Entrez la taille du tableau : ");
        int n = sc.nextInt();

        int[] tab = new int[n];

        // Remplissage du tableau aléatoire
        for (int i = 0; i < n; i++) {
            tab[i] = rand.nextInt(100); // valeurs entre 0 et 99
        }

        // Affichage du tableau avant tri
        System.out.println("\nTableau avant tri :");
        for (int val : tab) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Tri par sélection (tout dans main)
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (tab[j] < tab[minIndex]) {
                    minIndex = j;
                }
            }
            // Échange
            int temp = tab[i];
            tab[i] = tab[minIndex];
            tab[minIndex] = temp;
        }

        // Affichage du tableau après tri
        System.out.println("\nTableau après tri :");
        for (int val : tab) {
            System.out.print(val + " ");
        }
        System.out.println();

        sc.close();
    }
}
