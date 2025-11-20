public class Employecommision extends Employee{
    private double vente;
    private double commission;
     Employecommision( double salairebase , String nom , double vente,double commission){
         super(nom , salairebase);

         this.vente=vente;
        this.commission=commission;
    }


    public double DoubleCalcureSalarie(){
        return getSalairebase() *( vente+commission);
     }

    public double getVente() {
        return vente;
    }

    public void setVente(double vente) {
        this.vente = vente;
    }

    public double getCommission() {
        return commission;
    }

    public void setCommission(double commission) {
        this.commission = commission;
    }

    @Override
    public String toString() {
        return "Employecommision{" +
                "vente " + vente +
                ", commission=" + commission +

                '}';
    }
    }


