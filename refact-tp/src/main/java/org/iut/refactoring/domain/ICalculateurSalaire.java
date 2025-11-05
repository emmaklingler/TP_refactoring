package org.iut.refactoring.domain;

@FunctionalInterface
public interface ICalculateurSalaire {
    double calculerSalaire(Employe e);

    default double calculerBonus(Employe e) {
        return 0;
    }
}
