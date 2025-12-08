import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

       /*/ Personne p = new Personne(); //constrcuteur par default
        p.setNom("John");
        p.setPrenom("Doe");
        p.setAge(102);
        System.out.println(p);

        Personne p2 = new Personne("DIOUF","Awa",30);
        System.out.println(p2.toString());*/

        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Michael");
        etudiant.setPrenom("John");
        etudiant.setAge(30);
        etudiant.setFiliere("IA");
        etudiant.setClasse("L3");
        System.out.println(etudiant.toString());
    }


}