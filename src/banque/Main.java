import banque.frais.CalculFraisOperation;
import banque.frais.FraisRetrait;
import banque.frais.FraisVirement;
import banque.model.CompteBancaire;
import banque.model.ComptePremium;
import banque.model.CompteStandard;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    CompteBancaire c1 = new CompteStandard("STD001", "Aya");
    CompteBancaire c2 = new ComptePremium("PRE001", "Sara", 5000);

    c1.afficherInfos();
    System.out.println("Frais mensuels : " + c1.calculerFraisMensuels() + " MAD\n");

    c2.afficherInfos();
    System.out.println("Frais mensuels : " + c2.calculerFraisMensuels() + " MAD\n");

    CalculFraisOperation f1 = new FraisVirement();
    CalculFraisOperation f2 = new FraisRetrait() ;

    System.out.println(f1.calculer(1000));
    System.out.println(f2.calculer(1000));
}



