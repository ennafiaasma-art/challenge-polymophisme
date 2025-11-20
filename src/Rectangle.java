public class Rectangle extends Forme {
    private double largeur;
    private double hateur;

    Rectangle(double largeur,double hateur){
        this.largeur=largeur;
        this.hateur=hateur;
    }

    public double getHateur() {
        return hateur;
    }

    public void setHateur(double hateur) {
        this.hateur = hateur;
    }

    public double getLargeur() {
        return largeur;
    }

    public void setLargeur(double largeur) {
        this.largeur = largeur;

    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "largeur=" + largeur +
                ", hateur=" + hateur +
                '}';
    }
}
