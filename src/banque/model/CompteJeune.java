package banque.model;

public class CompteJeune extends CompteBancaire {

    public CompteJeune(String numero, String titulaire) {
        super(numero, titulaire);
    }

    @Override
    public double calculerFraisMensuels() {
        return 0.0;
    }
}