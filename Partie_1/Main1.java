package Partie_1; 
public class Main1 {
    public static void main(String[] args) {
        Incrementation inc = new Incrementation();

        System.out.println("Exercice 1 - Post-incrementation: ");
        inc.postIncrementation(2);

        System.out.println();

        System.out.println("Exercice 2 - Pre-incrementation: ");
        inc.preIncrementation(2);

        System.out.println();

        System.out.println("Exercice 3 - Mixte: ");
        inc.mixte(5);

        System.out.println();

        System.out.println("Exercice 4 - Pre-incrementation avec valeur: ");
        inc.preIncrementationValue(1);

        System.out.println();

        System.out.println("Exercice 5 - Sans incrementation: ");
        inc.sansIncrementation(3);

        System.out.println();
    }
}
