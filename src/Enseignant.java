public class Enseignant extends Personne {
    private String specialite;

    public Enseignant(String nom, String prenom, int age, String specialite) {
        super(nom, prenom, age);
        this.specialite = specialite;
    }

    @Override
    public void pointer() {
        System.out.println("Pointer pour argent");
    }

    @Override
    public String toString() {
        return "Enseignant{" +
                "specialite='" + specialite + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age +
                '}';
    }
}
