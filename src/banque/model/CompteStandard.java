package banque.model;

public class CompteStandard extends CompteBancaire {

    public CompteStandard(String numero, String titulaire) {
        super(numero, titulaire);
    }

    public CompteStandard(String numero, String titulaire, double solde) {
        super(numero, titulaire, solde);
    }

    @Override
    public double calculerFraisMensuels() {
        return 10.0;
    }
}
