import java.util.Scanner;

public class Exo4 {
    public static  int saisieTaille(){
        System.out.println("SAISIR TAILLE");
        int taille;
        Scanner scan = new Scanner(System.in);
        taille = scan.nextInt();
        return taille;
    }
    public static void saisirTab(int[] tab){
        Scanner scan = new Scanner(System.in);
        System.out.println("SAISIR TAB");
        for(int i = 0; i<tab.length; i++){
            System.out.println("Cellule : "+ (i+1));
            tab[i]= scan.nextInt();
        }
    }
    public static void printTab(int [] tab, int taille ) {
        for (int i = 0; i <  taille; i++){
            System.out.println(tab[i]);
        }
    }
    public static boolean verifParfait(int n){
        int somme = 0;
        for (int i = 1; i < n; i++){
            if(n%i==0)
                somme+=i;
        }
        return somme==n;
    }
    public static void transfert(int[] tab){
        int[] t1 = new int[tab.length];
        int[] t2 = new int[tab.length];
        int cpt1=0, cpt2=0;
        for(int i = 0; i<tab.length; i++){
            System.out.println(verifParfait(tab[i]));
            if(verifParfait(tab[i])){
                System.out.println("parfait"+tab[i]);
                t1[cpt1++] = tab[i];
            }
            if(tab[i]%2==0){
                t2[cpt2++] = tab[i];
            }
        }
        System.out.println("Les nombres paires:");
        printTab(t2,cpt2);
        System.out.println("Les nombres parfaits :");
        printTab(t1,cpt1);
    }
    public static void main(String[] args) {

        int taille = saisieTaille();
        int[] tab = new int[taille];
        saisirTab(tab);
        printTab(tab,taille);
        transfert(tab);

    }
}
