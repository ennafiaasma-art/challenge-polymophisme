public class CompteCourant extends Compte  {

    CompteCourant(int numero, double solde) {
        super(numero, solde);
    }

    @Override
    public void retirer(double montant) {
        if( (getSolde() - montant )>500){
            System.out.println("can have your money");
        }else{
            System.out.println("sorry you can't have money");
        }
    }

    @Override
    public void verser(double montant) {
        setSolde(getSolde()+montant) ;
    }
}


