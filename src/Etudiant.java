public class Etudiant extends Personne {
    private String classe;
    private String filiere;

    //constructeur avec args
    public Etudiant() {

    }

    public Etudiant(String classe, String filiere, String nom, String prenom,int age) {
        super(nom,prenom,age); //constructeur de la classe mere
        this.classe = classe;
        this.filiere = filiere;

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
                super.toString() +
                "classe='" + classe + '\'' +
                ", filiere='" + filiere + '\'' +
                '}';
    }
}
