package org.iut.refactoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculateurSalaireTest {

    @Test
    void testSalaireDeveloppeur6Ans() {
        Employe e = new Employe("1", "DEVELOPPEUR", "Alice", 50000, 6, "IT");
        assertEquals(69000.0, CalculateurSalaire.calculerSalaire(e), 0.01);
    }

    @Test
    void testSalaireChefDeProjet4Ans() {
        Employe e = new Employe("2", "CHEF DE PROJET", "Claire", 60000, 4, "RH");
        double salaire = CalculateurSalaire.calculerSalaire(e);
        assertEquals(104000.0, salaire, 0.01);
    }

    @Test
    void testSalaireStagiaire() {
        Employe e = new Employe("3", "STAGIAIRE", "David", 20000, 1, "IT");
        assertEquals(12000.0, CalculateurSalaire.calculerSalaire(e), 0.01);
    }

    @Test
    void testBonusChefDeProjet5Ans() {
        Employe e = new Employe("4", "CHEF DE PROJET", "Emma", 50000, 5, "Finance");
        assertEquals(13000.0, CalculateurSalaire.calculerBonus(e), 0.01);
    }

    @Test
    void testBonusDeveloppeur() {
        Employe e = new Employe("5", "DEVELOPPEUR", "Lucas", 50000, 4, "IT");
        assertEquals(0.0, CalculateurSalaire.calculerBonus(e), 0.01);
    }
}
