public class CompteEpargne extends Compte {
    private double montantIneret;
    public CompteEpargne(int n, double s,double montantIneret){
        super(n, s);
        this.montantIneret = montantIneret;
    }

    public double getTaux_intere() {
        return montantIneret;
    }


    public void setmontantIneret ( double montantIneret){
            this.montantIneret = montantIneret;
        }
        public void appliquerInteret () {
            double interet = getSolde() * montantIneret;
            setSolde(getSolde() + interet);
        }

    }
