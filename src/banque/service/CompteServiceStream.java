package banque.service;

import banque.model.CompteBancaire;
import java.util.List;
import java.util.stream.Collectors;

public class CompteServiceStream implements CompteService {

    @Override
    public long compterComptesEligibles(List<CompteBancaire> comptes) {
        return comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .count();
    }

    @Override
    public void afficherComptesEligibles(List<CompteBancaire> comptes) {
        comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .forEach(c -> System.out.println(c.getNumero() + " - " + c.getTitulaire()));
    }

    @Override
    public List<CompteBancaire> getComptesEligibles(List<CompteBancaire> comptes) {
        return comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getTitulairesEligibles(List<CompteBancaire> comptes) {
        return comptes.stream()
                .filter(c -> c.getSolde() >= 3000)
                .map(CompteBancaire::getTitulaire)
                .distinct()
                .collect(Collectors.toList());
    }
}
