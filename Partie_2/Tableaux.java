package Partie_2;
import java.util.Scanner;


//Partie 2
public class Tableaux {
    int[] tableaux;
    int[] copieTableaux;
    int taille, sommes;


    public Tableaux(int taille){
        this.sommes = 0;
        this.taille = taille;
        this.tableaux = new int[taille];
        this.copieTableaux = new int[taille];
    }

    //Ajout des nombres dans le tableau 
    public void ajoutTab(Scanner sc){
        //Scanner sc = new Scanner(System.in);
        for(int index = 0; index < taille; index++){
            System.out.println("Entrez vos nombre: ");
            tableaux[index] = sc.nextInt();
        }
        //sc.close();
    } 

    //Affichage des elements du tableau
    public void affichageTab(){
        for(int index = 0; index < taille; index++){
            System.out.print(tableaux[index] + " ");
        }
        
    }

    //Calcul et affichage des sommes des elements du tableau 
    public void calculSomme(){
        for(int index = 0; index < taille; index++){
            sommes = sommes + tableaux[index];
        }
        System.out.println("La somme des elements du tableau est " + sommes);
    }

    //Recherche de minimum et de maximum dans le tableau
    public void miniMaxDansTab(){
        int min = tableaux[0];
        int max = tableaux[0];

        for(int index = 0; index < taille; index++){
            if(min > tableaux[index]){
                min = tableaux[index];
            }
            if(max < tableaux[index]){
                max = tableaux[index];
            }
        }
        System.out.println("Le minimum element du tableau est " + min);
        System.out.println("Le maximum element du tableau est " + max);
    }

    //Copier le tableau precedent dans une nouvelle tableau
    public void copieTab(){
        for(int index = 0; index < taille; index++){
            copieTableaux[index] = tableaux[index];
            System.out.print(copieTableaux[index] + " ");
        }
    }

    //Partie 3
    

}
