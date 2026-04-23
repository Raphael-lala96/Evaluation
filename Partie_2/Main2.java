package Partie_2;
import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        TriEtRercherche tri = new TriEtRercherche(5);

        System.out.println("Exercice 6: Ajout d'element dans un tableau");
        tri.ajoutTab(sc);

        System.out.println();

        System.out.println("Exercice 7: Affichage du tableau");
        tri.affichageTab();

        System.out.println();

        System.out.println("Exercice 8: Calcul de la somme des elements du tableau");
        tri.calculSomme();

        System.out.println();

        System.out.println("Exercice 9: Trouver le minimum et le maximum du tableau");
        tri.miniMaxDansTab();

        System.out.println();

        System.out.println("Exercice 10: Copier le tableau dans un autre tableau");
        tri.copieTab();
        
        System.out.println();

        //Tri par selection
        System.out.println("Exercice 11: Tri par selection");
        tri.triParSelection();
        System.out.println("Tableau apres tri");
        tri.affichageTab();

        System.out.println();

        //Tri a bulles
        System.out.println("Exercice 12: Tri a bulles");
        tri.triABulles();
        System.out.println("Tableau apres tri");
        tri.affichageTab();

        System.out.println();

        //Recherche Lineaire
        System.out.println("Exercice 13: Recherche Lineaire");
        tri.rechercheLineaire(4);   

        System.out.println(); 

        //Recherche Binaire
        System.out.println("Exercice 14: Recherche Binaire");
        tri.rechercheBinaire(2);

        System.out.println();

        sc.close();
    }
}
