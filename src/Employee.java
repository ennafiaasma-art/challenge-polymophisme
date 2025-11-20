public class Employee {
    private String nom;
    private double salairebase;
    Employee(String nom,double salairebase){
        this.nom=nom;
        this.salairebase=salairebase;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public double getSalairebase() {
        return salairebase;
    }

    public void setSalairebase(double salairebase) {
        this.salairebase = salairebase;
    }
     public  double DoubleCalcureSalarie(){
        return salairebase ;
     }
}
