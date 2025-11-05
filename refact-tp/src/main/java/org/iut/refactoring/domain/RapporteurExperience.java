package org.iut.refactoring.domain;

import java.util.List;

public class RapporteurExperience implements IRapporteur {
    @Override
    public String getType() {
        return "EXPERIENCE";
    }

    @Override
    public void generer(List<Employe> employes, String filtre) {
        System.out.println("=== RAPPORT EXPERIENCE ===");
        employes.stream()
                .filter(e -> filtre == null || filtre.isEmpty() || e.getDivision().equals(filtre))
                .forEach(e -> System.out.println(e.getNom() + ": " + e.getExperience() + " ans"));
    }
}
