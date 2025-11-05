package org.iut.refactoring.infrastructure;

import org.iut.refactoring.domain.*;

import java.util.*;
import java.time.*;
import java.util.stream.Collectors;

public class GestionPersonnel {

    private final List<Employe> employes = new ArrayList<>();
    private final List<String> logs = new ArrayList<>();
    private final ICalculateurSalaire calculateur;
    private final List<IRapporteur> rapporteurs = new ArrayList<>();

    public GestionPersonnel(ICalculateurSalaire calculateur) {
        this.calculateur = calculateur;
        rapporteurs.add(new RapporteurSalaire(calculateur));
        rapporteurs.add(new RapporteurExperience());
        rapporteurs.add(new RapporteurDivision());
    }


    public void ajouteSalarie(String type, String nom, double salaireBase, int experience, String division) {
        String id = UUID.randomUUID().toString();
        Employe emp = new Employe(id, type, nom, salaireBase, experience, division);
        employes.add(emp);
        logs.add(LocalDateTime.now() + " - Ajout de l'employé: " + nom);
    }


    public double calculSalaire(String employeId) {
        return employes.stream()
                .filter(e -> e.getId().equals(employeId))
                .findFirst()
                .map(calculateur::calculerSalaire)
                .orElseGet(() -> {
                    System.out.println("ERREUR: impossible de trouver l'employé");
                    return 0.0;
                });
    }


    public double calculBonusAnnuel(String employeId) {
        return employes.stream()
                .filter(e -> e.getId().equals(employeId))
                .findFirst()
                .map(calculateur::calculerBonus)
                .orElseGet(() -> {
                    System.out.println("ERREUR: impossible de trouver l'employé");
                    return 0.0;
                });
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
        rapporteurs.stream()
                .filter(r -> r.getType().equalsIgnoreCase(typeRapport))
                .peek(r -> logs.add(LocalDateTime.now() + " - Rapport généré: " + typeRapport))
                .findFirst()
                .ifPresentOrElse(
                        r -> r.generer(employes, filtre),
                        () -> System.out.println("Type de rapport inconnu : " + typeRapport)
                );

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
