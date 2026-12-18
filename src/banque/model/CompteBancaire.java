package banque.model;

public abstract class CompteBancaire {
    private static int nombreComptes = 0;

    protected String numero;
    protected String titulaire;
    protected double solde;
    protected boolean actif;
    protected Double plafondRetrait;
    protected Devise devise;

    public CompteBancaire(String numero, String titulaire) {
        this(numero, titulaire, 0.0, new Devise("MAD", "DH"));
    }

    public CompteBancaire(String numero, String titulaire, double soldeInitial) {
        this(numero, titulaire, soldeInitial, new Devise("MAD", "DH"));
    }

    public CompteBancaire(String numero, String titulaire, double soldeInitial, Devise devise) {
        if (soldeInitial < 0) {
            throw new IllegalArgumentException("Le premier versement ne peut pas être négatif : " + soldeInitial);
        }
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.devise = (devise != null) ? devise : new Devise("MAD", "DH");
        this.actif = true;
        this.plafondRetrait = null;
        nombreComptes++;
    }

    public static int getNombreComptes() {
        return nombreComptes;
    }

    public abstract double calculerFraisMensuels();

    public void afficherInfos() {
        System.out.println("Compte [" + numero + "] - Titulaire: " + titulaire
                + " | Solde: " + solde + " " + devise.getSymbole()
                + " | Actif: " + actif
                + " | Plafond: " + (plafondRetrait != null ? plafondRetrait + " " + devise.getSymbole() : "Non défini")
                + " | Frais mensuels: " + calculerFraisMensuels() + " " + devise.getSymbole());
    }

    public double getSolde() {
        return solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public String getNumero() {
        return numero;
    }

    public boolean isActif() {
        return actif;
    }

    public Double getPlafondRetrait() {
        return plafondRetrait;
    }

    public Devise getDevise() {
        return devise;
    }
}