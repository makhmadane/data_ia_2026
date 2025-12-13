public abstract class Personne {

    //Attributs
    protected   String nom;
    protected String prenom;
    protected int age;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age <=100)
            this.age = age;
    }

    /*public void affiche(){
        System.out.println(this.nom+" "+this.prenom+" "+this.age);
    }*/

    @Override
    public String toString() {
        return "Personne{" +
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age +
                '}';
    }
    //args
    public Personne(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    //default
    public Personne() {

    }

    //heritage
    public  abstract void pointer();

}
