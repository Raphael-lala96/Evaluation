package Partie_1;
public class Incrementation {
   int i;
   int res;

   public Incrementation(){
       this.i = 0;
       this.res = 0;
   }

   public int preIncrementation(int i){
       this.i = i;
       res = ++i;
       System.out.println("L'incrementation i est " + i);//i est incrementé avant d'être utilisé
       System.out.println("Le resultat de l'incrementation est " + res);//res prend la valeur de i après l'incrementation
       return res;
   }

   public int postIncrementation(int i){
       this.i = i;
       res = i++;
       System.out.println("L'incrementation i est " + i);//i est incrementé après être utilisé
       System.out.println("Le resultat de l'incrementation est " + res);//res prend la valeur de i avant l'incrementation
       return res;  
   }

   public int mixte(int i){
       this.i = i;
       res = i++ + ++i;
       System.out.println("L'incrementation i est " + i);//i est incrementé après être utilisé
       System.out.println("Le resultat de l'incrementation est " + res);//res prend la valeur de i avant l'incrementation
       return res;  
   }

   public int preIncrementationValue(int i){
       this.i = i;
       res = ++i + ++i;
       System.out.println("L'incrementation i est " + i);//i est incrementé avant d'être utilisé          
       System.out.println("Le resultat de l'incrementation est " + res);//res prend la valeur de i après l'incrementation
       return res;
   }

   public int sansIncrementation(int i){
       this.i = i;
       res = i + 2;
       i = i + 1;
       System.out.println("L'incrementation i est " + i);//i est incrementé après être utilisé
       System.out.println("Le resultat de l'incrementation est " + res);//res prend la valeur de i avant l'incrementation
       return res;  
   }
}
