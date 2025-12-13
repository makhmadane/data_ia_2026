public class Etudiant extends Personne {
    private String classe;
    private String filiere;
    public static int compteur = 0;

    //constructeur avec args
    public Etudiant() {
        compteur++;
    }

    @Override
    public void pointer() {
        System.out.println("Pointer pour avoir acces");
    }

    public Etudiant(String classe, String filiere, String nom, String prenom,int age) {
        super(nom,prenom,age); //constructeur de la classe mere
        this.classe = classe;
        this.filiere = filiere;
        compteur++;

    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getFiliere() {
        return filiere;
    }

    public void setFiliere(String filiere) {
        this.filiere = filiere;
    }

    public void calculerMoy(){
    //Implememnt
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "classe='" + classe + '\'' +
                ", filiere='" + filiere + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age +
                '}';
    }

    public static int getCompteur() {
        return compteur;
    }
}
