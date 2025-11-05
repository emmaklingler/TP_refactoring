package org.iut.refactoring;

import org.iut.refactoring.domain.Employe;
import org.iut.refactoring.domain.RapporteurDivision;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RapporteurDivisionTest {

    private ByteArrayOutputStream sortie;
    private RapporteurDivision rapporteur;

    @BeforeEach
    void setUp() {
        sortie = new ByteArrayOutputStream();
        System.setOut(new PrintStream(sortie));
        rapporteur = new RapporteurDivision();
    }

    @Test
    void testAfficheBonNombreEmployes() {
        List<Employe> employes = List.of(
                new Employe("1", "DEV", "Alice", 50000, 6, "IT"),
                new Employe("2", "DEV", "Bob", 50000, 4, "IT"),
                new Employe("3", "DEV", "Charlie", 50000, 4, "RH")
        );

        rapporteur.generer(employes, null);

        String output = sortie.toString();
        assertTrue(output.contains("IT: 2 employés"));
        assertTrue(output.contains("RH: 1 employés"));
    }
}
