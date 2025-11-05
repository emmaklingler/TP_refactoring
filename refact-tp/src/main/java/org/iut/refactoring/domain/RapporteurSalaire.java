package org.iut.refactoring.domain;

import java.util.List;

public class RapporteurSalaire implements IRapporteur {

    private final ICalculateurSalaire calculateur;

    public RapporteurSalaire(ICalculateurSalaire calculateur) {
        this.calculateur = calculateur;
    }

    @Override
    public String getType() {
        return "SALAIRE";
    }

    @Override
    public void generer(List<Employe> employes, String filtre) {
        System.out.println("=== RAPPORT SALAIRE ===");
        employes.stream()
                .filter(e -> filtre == null || filtre.isEmpty() || e.getDivision().equals(filtre))
                .forEach(e -> System.out.println(e.getNom() + ": " + calculateur.calculerSalaire(e) + " €"));
    }
}
