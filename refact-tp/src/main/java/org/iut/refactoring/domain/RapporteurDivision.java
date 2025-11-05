package org.iut.refactoring.domain;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RapporteurDivision implements IRapporteur {
    @Override
    public String getType() {
        return "DIVISION";
    }

    @Override
    public void generer(List<Employe> employes, String filtre) {
        System.out.println("=== RAPPORT DIVISION ===");
        Map<String, Long> stats = employes.stream()
                .collect(Collectors.groupingBy(Employe::getDivision, Collectors.counting()));

        stats.forEach((div, count) ->
                System.out.println(div + ": " + count + " employés"));
    }
}
