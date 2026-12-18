package banque.model;

public class ComptePremium extends CompteBancaire {

    public ComptePremium(String numero, String titulaire) {
        super(numero, titulaire);
    }

    public ComptePremium(String numero, String titulaire, double solde) {
        super(numero, titulaire, solde);
    }

    @Override
    public double calculerFraisMensuels() {
        return 25.0;
    }
}
