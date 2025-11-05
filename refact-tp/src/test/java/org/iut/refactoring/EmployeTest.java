package org.iut.refactoring;

import org.iut.refactoring.domain.Employe;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeTest {

    @Test
    void testGettersEtSetters() {
        Employe e = new Employe("1", "DEVELOPPEUR", "Alice", 50000, 5, "IT");

        assertEquals("1", e.getId());
        assertEquals("DEVELOPPEUR", e.getType());
        assertEquals("Alice", e.getNom());
        assertEquals(50000, e.getSalaireBase());
        assertEquals(5, e.getExperience());
        assertEquals("IT", e.getDivision());

        e.setType("CHEF DE PROJET");
        assertEquals("CHEF DE PROJET", e.getType());
    }
}
