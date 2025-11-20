public class Employehoraire extends Employee {
    private double heuretreveillee;
    private double tauxhoraire;
    Employehoraire( String nom , double salairebase , double heuretreveillee,double tauxhoraire){
        this.heuretreveillee=heuretreveillee;
        this.tauxhoraire=tauxhoraire;
        super(nom ,salairebase);

    }
    public  double DoubleCalcureSalarie(){
        return (heuretreveillee*tauxhoraire)+getSalairebase();
    }


    public double getHeuretreveillee() {
        return heuretreveillee;
    }

    public void setHeuretreveillee(double heuretreveillee) {
        this.heuretreveillee = heuretreveillee;
    }

    public double getTauxhoraire() {
        return tauxhoraire;
    }

    public void setTauxhoraire(double tauxhoraire) {
        this.tauxhoraire = tauxhoraire;
    }

    @Override
    public String toString() {
        return "Employehoraire{" +
                "heuretreveillee=" + heuretreveillee +
                ", tauxhoraire=" + tauxhoraire +
                '}';
    }
}
