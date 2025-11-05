package org.iut.refactoring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class GestionPersonnelTest {

    private GestionPersonnel gestion;

    @BeforeEach
    void setUp() {
        gestion = new GestionPersonnel();
    }

    @Test
    void testAjoutEtRecuperation() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        List<Employe> employes = gestion.getEmployes();
        assertEquals(1, employes.size());
        assertEquals("Alice", employes.get(0).getNom());
    }

    @Test
    void testCalculSalaireDeveloppeur() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Bob", 40000, 12, "IT");
        String id = gestion.getEmployes().get(0).getId();
        double salaire = gestion.calculSalaire(id);
        assertEquals(57960.0, salaire, 0.01);
    }

    @Test
    void testPromotionEmploye() {
        gestion.ajouteSalarie("STAGIAIRE", "Charlie", 15000, 1, "RH");
        String id = gestion.getEmployes().get(0).getId();
        boolean result = gestion.avancementEmploye(id, "DEVELOPPEUR");
        assertTrue(result);
        assertEquals("DEVELOPPEUR", gestion.getEmployes().get(0).getType());
    }

    @Test
    void testEmployeInexistant() {
        assertFalse(gestion.avancementEmploye("id_invalide", "DEVELOPPEUR"));
        assertEquals(0.0, gestion.calculSalaire("id_invalide"));
    }

    @Test
    void testGetEmployesParDivision() {
        gestion.ajouteSalarie("DEVELOPPEUR", "Alice", 50000, 6, "IT");
        gestion.ajouteSalarie("CHEF DE PROJET", "Bob", 60000, 4, "RH");
        gestion.ajouteSalarie("STAGIAIRE", "Charlie", 20000, 1, "IT");

        var it = gestion.getEmployesParDivision("IT");
        var rh = gestion.getEmployesParDivision("RH");

        assertEquals(2, it.size());
        assertEquals(1, rh.size());
        assertEquals("Alice", it.get(0).getNom());
        assertEquals("Charlie", it.get(1).getNom());
    }
}
