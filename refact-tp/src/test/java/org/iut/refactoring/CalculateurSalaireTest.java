package org.iut.refactoring;

import org.iut.refactoring.domain.CalculateurSalaire;
import org.iut.refactoring.domain.Employe;
import org.iut.refactoring.domain.ICalculateurSalaire;
import org.iut.refactoring.infrastructure.GestionPersonnel;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculateurSalaireTest {

    private final ICalculateurSalaire calc = new CalculateurSalaire();

    @Test
    void testSalaireDeveloppeur6Ans() {
        Employe e = new Employe("1", "DEVELOPPEUR", "Alice", 50000, 6, "IT");
        assertEquals(69000.0, calc.calculerSalaire(e), 0.01);
    }

    @Test
    void testSalaireChefDeProjet4Ans() {
        Employe e = new Employe("2", "CHEF DE PROJET", "Claire", 60000, 4, "RH");
        double salaire = calc.calculerSalaire(e);
        assertEquals(104000.0, salaire, 0.01);
    }

    @Test
    void testSalaireStagiaire() {
        Employe e = new Employe("3", "STAGIAIRE", "David", 20000, 1, "IT");
        assertEquals(12000.0, calc.calculerSalaire(e), 0.01);
    }

    @Test
    void testBonusChefDeProjet5Ans() {
        Employe e = new Employe("4", "CHEF DE PROJET", "Emma", 50000, 5, "Finance");
        assertEquals(13000.0, calc.calculerBonus(e), 0.01);
    }

    @Test
    void testBonusDeveloppeur() {
        Employe e = new Employe("5", "DEVELOPPEUR", "Lucas", 50000, 4, "IT");
        assertEquals(0.0, calc.calculerBonus(e), 0.01);
    }

    @Test
    void testCalculSalaireAvecMock() {
        ICalculateurSalaire fauxCalculateur = e -> 9999.0;

        GestionPersonnel gestion = new GestionPersonnel(fauxCalculateur);
        gestion.ajouteSalarie("STAGIAIRE", "Max", 10000, 1, "IT");

        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);

        assertEquals(9999.0, salaire, 0.01, "Le mock doit forcer le salaire à 9999.0");
    }
}
