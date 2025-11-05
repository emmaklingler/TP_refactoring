package org.iut.refactoring;

import org.iut.refactoring.domain.CalculateurSalaire;
import org.iut.refactoring.infrastructure.GestionPersonnel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestionPersonnelTest {

    private GestionPersonnel gestion;

    @BeforeEach
    void setUp() {

        gestion = new GestionPersonnel(new CalculateurSalaire());
    }

    @Test
    void testCalculSalaireDeveloppeur6Ans() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);
        assertEquals(69000.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireDeveloppeur12Ans() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Bob", 40000, 12, "IT");
        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);
        assertEquals(57960.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireChefDeProjet() {
        gestion.ajouteSalarie("CHEF DE PROJET", "Claire", 60000, 4, "RH");
        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);
        assertEquals(104000.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireStagiaire() {
        gestion.ajouteSalarie("STAGIAIRE", "David", 20000, 1, "IT");
        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);
        assertEquals(12000.0, salaire, 0.01);
    }

    @Test
    void testSalaireEmployeInexistant() {
        double salaire = gestion.calculSalaire("id_invalide");
        assertEquals(0.0, salaire, 0.01);
    }

    @Test
    void testCalculBonusChefDeProjet() {
        gestion.ajouteSalarie("CHEF DE PROJET", "Emma", 50000, 5, "Finance");
        String id = gestion.getEmployes().get(0).getId();
        double bonus = gestion.calculBonusAnnuel(id);
        assertEquals(13000.0, bonus, 0.01);
    }

    @Test
    void testCalculBonusDeveloppeur() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Lucas", 50000, 4, "IT");
        String id = gestion.getEmployes().get(0).getId();
        double bonus = gestion.calculBonusAnnuel(id);
        assertEquals(0.0, bonus, 0.01);
    }

    @Test
    void testPromotionEmployeReussie() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        String id = gestion.getEmployes().get(0).getId();
        boolean resultat = gestion.avancementEmploye(id, "CHEF DE PROJET");
        assertTrue(resultat);
    }

    @Test
    void testPromotionEmployeInexistant() {
        boolean resultat = gestion.avancementEmploye("id_invalide", "CHEF DE PROJET");
        assertFalse(resultat);
    }

    @Test
    void testAjoutAjouteBienUnEmploye() {
        int tailleAvant = gestion.getEmployes().size();
        gestion.ajouteSalarie("STAGIAIRE", "Max", 10000, 1, "IT");
        assertEquals(tailleAvant + 1, gestion.getEmployes().size());
    }

    @Test
    void testGetEmployesParDivision() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        gestion.ajouteSalarie("STAGIAIRE", "Bob", 10000, 1, "RH");
        gestion.ajouteSalarie("CHEF DE PROJET", "Charlie", 60000, 4, "IT");

        var employesIT = gestion.getEmployesParDivision("IT");
        var employesRH = gestion.getEmployesParDivision("RH");

        assertEquals(2, employesIT.size(), "La division IT doit contenir 2 employés");
        assertEquals(1, employesRH.size(), "La division RH doit contenir 1 employé");

        assertEquals("Alice", employesIT.get(0).getNom());
        assertEquals("Charlie", employesIT.get(1).getNom());
    }
}
