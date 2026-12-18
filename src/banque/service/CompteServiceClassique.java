package banque.service;

import banque.model.CompteBancaire;
import java.util.ArrayList;
import java.util.List;

public class CompteServiceClassique implements CompteService {

    @Override
    public long compterComptesEligibles(List<CompteBancaire> comptes) {
        long compteur = 0;
        for (CompteBancaire c : comptes) {
            if (c.getSolde() >= 3000) {
                compteur++;
            }
        }
        return compteur;
    }

    @Override
    public void afficherComptesEligibles(List<CompteBancaire> comptes) {
        for (CompteBancaire c : comptes) {
            if (c.getSolde() >= 3000) {
                System.out.println(c.getNumero() + " - " + c.getTitulaire());
            }
        }
    }

    @Override
    public List<CompteBancaire> getComptesEligibles(List<CompteBancaire> comptes) {
        List<CompteBancaire> resultat = new ArrayList<>();
        for (CompteBancaire c : comptes) {
            if (c.getSolde() >= 3000) {
                resultat.add(c);
            }
        }
        return resultat;
    }

    @Override
    public List<String> getTitulairesEligibles(List<CompteBancaire> comptes) {
        List<String> resultat = new ArrayList<>();
        for (CompteBancaire c : comptes) {
            if (c.getSolde() >= 3000) {
                String nom = c.getTitulaire();
                if (!resultat.contains(nom)) {
                    resultat.add(nom);
                }
            }
        }
        return resultat;
    }
}
