public class Moyenne {
    public static void main(String[] args) {

        double note1 = 12;
        double note2 = 8;
        double note3 = 14;

        double moyenne = (note1 + note2 + note3) / 3;

        System.out.println("Note 1 : " + note1);
        System.out.println("Note 2 : " + note2);
        System.out.println("Note 3 : " + note3);
        System.out.println("Moyenne : " + moyenne);

        if (moyenne >= 10) {
            System.out.println("Résultat : Admis ✓");
        } else {
            System.out.println("Résultat : Ajourné ✗");
        }

    }
}