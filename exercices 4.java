
import java.util.Scanner;

public class Bienvenue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrez votre nom : ");
        String nom = scanner.nextLine();

        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();

        System.out.println("Bienvenue " + nom + " !");
        System.out.println("Vous avez " + age + " ans.");

        scanner.close();
    }
}