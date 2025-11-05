package org.iut.refactoring;

import org.iut.refactoring.domain.Employe;
import org.iut.refactoring.domain.RapporteurExperience;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RapporteurExperienceTest {

    private ByteArrayOutputStream sortie;
    private RapporteurExperience rapporteur;

    @BeforeEach
    void setUp() {
        sortie = new ByteArrayOutputStream();
        System.setOut(new PrintStream(sortie));
        rapporteur = new RapporteurExperience();
    }

    @Test
    void testAfficheExperience() {
        List<Employe> employes = List.of(
                new Employe("1", "DEVELOPPEUR", "Alice", 50000, 6, "IT"),
                new Employe("2", "CHEF DE PROJET", "Bob", 60000, 4, "RH")
        );

        rapporteur.generer(employes, "IT");

        String output = sortie.toString();
        assertTrue(output.contains("Alice"));
        assertTrue(output.contains("6 ans"));
        assertFalse(output.contains("Bob"));
    }
}
