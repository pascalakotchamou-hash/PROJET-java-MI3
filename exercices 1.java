import java.util.Scanner;

public class Factoriel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez un nombre entier : ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Erreur : le factoriel d'un nombre négatif n'existe pas !");
        } else {
            long factoriel = 1;

            for (int i = 1; i <= n; i++) {
                factoriel = factoriel * i;
            }

            System.out.println("Le factoriel de " + n + " est : " + factoriel);
        }

        scanner.close();
    }
}