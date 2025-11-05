package org.iut.refactoring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GestionPersonnelTest {

    private GestionPersonnel gestion;

    @BeforeEach
    void setUp() {
        gestion = new GestionPersonnel();
    }

    @Test
    void testCalculSalaireDeveloppeur6Ans() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        String id = (String) gestion.employes.get(0)[0];
        double salaire = gestion.calculSalaire(id);
        assertEquals(69000.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireDeveloppeur12Ans() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Bob", 40000, 12, "IT");
        String id = (String) gestion.employes.get(0)[0];
        double salaire = gestion.calculSalaire(id);
        assertEquals(57960.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireChefDeProjet() {
        gestion.ajouteSalarie("CHEF DE PROJET", "Claire", 60000, 4, "RH");
        String id = (String) gestion.employes.get(0)[0];
        double salaire = gestion.calculSalaire(id);
        assertEquals(99000.0 + 5000.0, salaire, 0.01);
    }

    @Test
    void testCalculSalaireStagiaire() {
        gestion.ajouteSalarie("STAGIAIRE", "David", 20000, 1, "IT");
        String id = (String) gestion.employes.get(0)[0];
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
        String id = (String) gestion.employes.get(0)[0];
        double bonus = gestion.calculBonusAnnuel(id);
        assertEquals(13000.0, bonus, 0.01);
    }

    @Test
    void testCalculBonusDeveloppeur() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Lucas", 50000, 4, "IT");
        String id = (String) gestion.employes.get(0)[0];
        double bonus = gestion.calculBonusAnnuel(id);
        assertEquals(0.0, bonus, 0.01);
    }

    @Test
    void testPromotionEmployeReussie() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        String id = (String) gestion.employes.get(0)[0];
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
        int tailleAvant = gestion.employes.size();
        gestion.ajouteSalarie("STAGIAIRE", "Max", 10000, 1, "IT");
        assertEquals(tailleAvant + 1, gestion.employes.size());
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


        assertEquals("Alice", employesIT.get(0)[2]);
        assertEquals("Charlie", employesIT.get(1)[2]);
    }

}
