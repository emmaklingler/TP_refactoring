package org.iut.refactoring;

import java.util.*;
import java.time.*;
import java.util.stream.Collectors;

public class GestionPersonnel {

    private final List<Employe> employes = new ArrayList<>();
    private final List<String> logs = new ArrayList<>();

    public void ajouteSalarie(String type, String nom, double salaireBase, int experience, String division) {
        String id = UUID.randomUUID().toString();
        Employe emp = new Employe(id, type, nom, salaireBase, experience, division);
        employes.add(emp);
        logs.add(LocalDateTime.now() + " - Ajout de l'employé: " + nom);
    }

    public double calculSalaire(String employeId) {
        Employe emp = rechercherEmployeParId(employeId);
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return 0;
        }
        return CalculateurSalaire.calculerSalaire(emp);
    }

    public double calculBonusAnnuel(String employeId) {
        Employe emp = rechercherEmployeParId(employeId);
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return 0;
        }
        return CalculateurSalaire.calculerBonus(emp);
    }

    public boolean avancementEmploye(String id, String nouveauType) {
        Employe emp = rechercherEmployeParId(id);
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return false;
        }
        emp.setType(nouveauType);
        logs.add(LocalDateTime.now() + " - Employé promu: " + emp.getNom());
        System.out.println("Employé promu avec succès!");
        return true;
    }

    public List<Employe> getEmployesParDivision(String division) {
        return employes.stream()
                .filter(e -> e.getDivision().equals(division))
                .collect(Collectors.toList());
    }

    public void generationRapport(String typeRapport, String filtre) {
        System.out.println("=== RAPPORT: " + typeRapport + " ===");
        switch (typeRapport) {
            case "SALAIRE" -> employes.stream()
                    .filter(e -> filtre == null || filtre.isEmpty() || e.getDivision().equals(filtre))
                    .forEach(e -> System.out.println(e.getNom() + ": " + calculSalaire(e.getId()) + " €"));
            case "EXPERIENCE" -> employes.stream()
                    .filter(e -> filtre == null || filtre.isEmpty() || e.getDivision().equals(filtre))
                    .forEach(e -> System.out.println(e.getNom() + ": " + e.getExperience() + " années"));
            case "DIVISION" -> {
                Map<String, Long> compteurDivisions = employes.stream()
                        .collect(Collectors.groupingBy(Employe::getDivision, Collectors.counting()));
                compteurDivisions.forEach((div, nb) ->
                        System.out.println(div + ": " + nb + " employés"));
            }
        }
        logs.add(LocalDateTime.now() + " - Rapport généré: " + typeRapport);
    }

    private Employe rechercherEmployeParId(String id) {
        return employes.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void printLogs() {
        System.out.println("=== LOGS ===");
        logs.forEach(System.out::println);
    }

    public List<Employe> getEmployes() {
        return employes;
    }

    public List<String> getLogs() {
        return logs;
    }
}
