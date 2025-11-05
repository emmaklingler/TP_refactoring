package org.iut.refactoring;

public class CalculateurSalaire {

    public static double calculerSalaire(Employe e) {
        double salaire = e.getSalaireBase();
        int exp = e.getExperience();

        return switch (e.getType()) {
            case "DEVELOPPEUR" ->
                    salaire * 1.2 * (exp > 5 ? 1.15 : 1) * (exp > 10 ? 1.05 : 1);
            case "CHEF DE PROJET" ->
                    salaire * 1.5 * (exp > 3 ? 1.1 : 1) + 5000;
            case "STAGIAIRE" -> salaire * 0.6;
            default -> salaire;
        };
    }

    public static double calculerBonus(Employe e) {
        if ("CHEF DE PROJET".equals(e.getType())) {
            double bonus = e.getSalaireBase() * 0.2;
            if (e.getExperience() > 3) bonus *= 1.3;
            return bonus;
        }
        return 0;
    }
}
