package banque.service;

import banque.model.CompteBancaire;
import java.util.List;

public interface CompteService {

    long compterComptesEligibles(List<CompteBancaire> comptes);

    void afficherComptesEligibles(List<CompteBancaire> comptes);

    List<CompteBancaire> getComptesEligibles(List<CompteBancaire> comptes);

    List<String> getTitulairesEligibles(List<CompteBancaire> comptes);
}
