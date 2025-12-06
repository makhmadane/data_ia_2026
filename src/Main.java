import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        final int N = 5; // constante
        int i ;
      /*  int a  ;
        double c ;
        char d = 'a';
        String e ;

        System.out.println(N);
        System.out.println("Saisir un entier");
        a =  sc.nextInt();
        System.out.println("Saisir une reel");
        c = sc.nextDouble();
        System.out.println("Saisir une chaine");
        e = sc.nextLine();
        System.out.println(a);
        System.out.println(c);
        System.out.println(e);



        if(a<5){
            System.out.println("salut");
        }

        for (i = 0; i<5 ; i++ ){
            System.out.println("i = "+i);
        }*/

        int[] tab = new int[N]; //declaration
        for(i = 0 ; i < N ; i++){ //Parcourir
            tab[i] = sc.nextInt();
        }

        for (i = 0 ; i < N ; i++){
            System.out.println(tab[i]);
        }
    }
}