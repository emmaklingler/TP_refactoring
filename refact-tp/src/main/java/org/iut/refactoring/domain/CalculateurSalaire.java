package org.iut.refactoring.domain;

public class CalculateurSalaire implements ICalculateurSalaire {

    @Override
    public double calculerSalaire(Employe e) {
        double base = e.getSalaireBase();
        int xp = e.getExperience();

        return switch (e.getType()) {
            case "DEVELOPPEUR" -> {
                double s = base * 1.2;
                if (xp > 5) s *= 1.15;
                if (xp > 10) s *= 1.05;
                yield s;
            }
            case "CHEF DE PROJET" -> {
                double s = base * 1.5;
                if (xp > 3) s *= 1.1;
                yield s + 5000;
            }
            case "STAGIAIRE" -> base * 0.6;
            default -> base;
        };
    }

    @Override
    public double calculerBonus(Employe e) {
        double base = e.getSalaireBase();
        int xp = e.getExperience();

        return switch (e.getType()) {
            case "CHEF DE PROJET" -> xp > 3 ? base * 0.2 * 1.3 : base * 0.2;
            default -> 0;
        };
    }
}
