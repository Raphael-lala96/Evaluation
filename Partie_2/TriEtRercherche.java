package Partie_2;
public class TriEtRercherche extends Tableaux {

    public TriEtRercherche(int taille) {
        super(taille);//Appel du constructeur de la classe parent
    }

    //Tri par selection
    public void triParSelection(){
        for(int index = 0; index < taille; index++){
            int iMin = index;
            for(int jndex = index + 1; jndex < taille; jndex++){
                if(tableaux[jndex] < tableaux[index]){
                    iMin = jndex;
                    int tmp = tableaux[index];
                    tableaux[index] = tableaux[iMin];
                    tableaux[iMin] = tmp;
                }
            }
        }
    }

    //Tri a bulles
    public void triABulles(){
        for(int index = 0; index < taille; index++){
            for(int jndex = 0; jndex < taille - 1; jndex++){
                if (tableaux[jndex] > tableaux[jndex + 1]){
                    int tmp = tableaux[jndex];
                    tableaux[jndex] = tableaux[jndex + 1];
                    tableaux[jndex + 1] = tmp;
                }
            }
        }
    }

    //Recherche Lineaire
    public int rechercheLineaire(int element){
        for(int index = 0; index < taille; index++){
            if(tableaux[index] == element){
                System.out.println("Element trouve a l'index : " + index);
                return index;
            }
        }
        System.out.println("Element non trouve");
        return -1;
    }

    //Recherche Binaire
    public int rechercheBinaire(int element){
        int debut = 0;
        int fin = taille - 1;                               
        while(debut <= fin){
            int milieu = (debut + fin) / 2;
            if(tableaux[milieu] == element){
                System.out.println("Element trouve a l'index : " + milieu);
                return milieu;
            }
            else if(tableaux[milieu] < element){
                debut = milieu + 1;
            }
            else{
                fin = milieu - 1;
            }
        }
        System.out.println("Element non trouve");
        return -1;
    }    
}
