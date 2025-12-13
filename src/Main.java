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

        Etudiant etudiant = new Etudiant("IA","L3","Michael","John",30);
        System.out.println(etudiant.toString());


        Etudiant etudiant2 = new Etudiant("IA","L3","Michael","John",30);
        System.out.println(etudiant2.toString());

        Personne etudiant3 = new Etudiant("IA","L3","Michael","John",30);
        System.out.println(etudiant3.toString());

        Enseignant enseignant = new Enseignant("IA","L3",40,"JAVA");
        System.out.println(enseignant.toString());


        System.out.println(Etudiant.compteur);
        System.out.println(Etudiant.getCompteur());

        Personne[] personnes = new Personne[3];

        personnes[0] = etudiant;
        personnes[1] = enseignant;
        personnes[2] = etudiant2;

        for (Personne p : personnes) {
            if(p instanceof Etudiant) {
                System.out.println(p.toString());
            }

        }


    }


}