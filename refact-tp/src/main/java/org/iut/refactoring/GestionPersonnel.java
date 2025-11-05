package org.iut.refactoring;

import java.util.*;
import java.time.*;

public class GestionPersonnel {
    
    public ArrayList<Object[]> employes = new ArrayList<>();
    public HashMap<String, Double> salairesEmployes = new HashMap<>();
    public ArrayList<String> logs = new ArrayList<>();
    
    public void ajouteSalarie(String type, String nom, double salaireDeBase, int experience, String equipe) {
        Object[] emp = new Object[6];
        emp[0] = UUID.randomUUID().toString();
        emp[1] = type;
        emp[2] = nom;
        emp[3] = salaireDeBase;
        emp[4] = experience;
        emp[5] = equipe;
        
        employes.add(emp);
        
        double salaireFinal = salaireDeBase;
        if (type.equals("DEVELOPPEUR")) {
            salaireFinal = salaireDeBase * 1.2;
            if (experience > 5) {
                salaireFinal = salaireFinal * 1.15;
            }
        } else if (type.equals("CHEF DE PROJET")) {
            salaireFinal = salaireDeBase * 1.5;
            if (experience > 3) {
                salaireFinal = salaireFinal * 1.1;
            }
        } else if (type.equals("STAGIAIRE")) {
            salaireFinal = salaireDeBase * 0.6;
        }
        
        salairesEmployes.put((String)emp[0], salaireFinal);
        
        logs.add(LocalDateTime.now() + " - Ajout de l'employé: " + nom);
    }
    
    public double calculSalaire(String employeId) {
        Object[] emp = null;
        for (Object[] e : employes) {
            if (e[0].equals(employeId)) {
                emp = e;
                break;
            }
        }
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return 0;
        }
        
        String type = (String) emp[1];
        double salaireDeBase = (double) emp[3];
        int experience = (int) emp[4];
        
        double salaireFinal = salaireDeBase;
        if (type.equals("DEVELOPPEUR")) {
            salaireFinal = salaireDeBase * 1.2;
            if (experience > 5) {
                salaireFinal = salaireFinal * 1.15;
            }
            if (experience > 10) {
                salaireFinal = salaireFinal * 1.05;
            }
        } else if (type.equals("CHEF DE PROJET")) {
            salaireFinal = salaireDeBase * 1.5;
            if (experience > 3) {
                salaireFinal = salaireFinal * 1.1;
            }
            salaireFinal = salaireFinal + 5000;
        } else if (type.equals("STAGIAIRE")) {
            salaireFinal = salaireDeBase * 0.6;
            // Pas de bonus pour les stagiaires
        } else {
            salaireFinal = salaireDeBase;
        }
        return salaireFinal;
    }
    
    public void generationRapport(String typeRapport, String filtre) {
        System.out.println("=== RAPPORT: " + typeRapport + " ===");
        
        if (typeRapport.equals("SALAIRE")) {
            for (Object[] emp : employes) {
                if (filtre == null || filtre.isEmpty() || 
                    emp[5].equals(filtre)) {
                    String id = (String) emp[0];
                    String nom = (String) emp[2];
                    double salaire = calculSalaire(id);
                    System.out.println(nom + ": " + salaire + " €");
                }
            }
        } else if (typeRapport.equals("EXPERIENCE")) {
            for (Object[] emp : employes) {
                if (filtre == null || filtre.isEmpty() || 
                    emp[5].equals(filtre)) {
                    String nom = (String) emp[2];
                    int exp = (int) emp[4];
                    System.out.println(nom + ": " + exp + " années");
                }
            }
        } else if (typeRapport.equals("DIVISION")) {
            HashMap<String, Integer> compteurDivisions = new HashMap<>();
            for (Object[] emp : employes) {
                String div = (String) emp[5];
                compteurDivisions.put(div, compteurDivisions.getOrDefault(div, 0) + 1);
            }
            for (Map.Entry<String, Integer> entry : compteurDivisions.entrySet()) {
                System.out.println(entry.getKey() + ": " + entry.getValue() + " employés");
            }
        }
        logs.add(LocalDateTime.now() + " - Rapport généré: " + typeRapport);
    }

    public boolean avancementEmploye(String id, String nouveauType) {
        Object[] emp = rechercherEmployeParId(id);
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return false;
        }

        emp[1] = nouveauType; // on modifie bien le type
        logs.add(LocalDateTime.now() + " - Employé promu: " + emp[2]);
        System.out.println("Employé promu avec succès!");
        return true;
    }


    public ArrayList<Object[]> getEmployesParDivision(String division) {
        ArrayList<Object[]> resultat = new ArrayList<>();
        for (Object[] emp : employes) {
            if (emp[5].equals(division)) {
                resultat.add(emp); 
            }
        }
        return resultat;
    }
    
    public void printLogs() {
        System.out.println("=== LOGS ===");
        for (String log : logs) {
            System.out.println(log);
        }
    }

    public double calculBonusAnnuel(String id) {
        Object[] emp = rechercherEmployeParId(id);
        if (emp == null) {
            System.out.println("ERREUR: impossible de trouver l'employé");
            return 0;
        }

        String type = (String) emp[1];
        double salaireBase = (double) emp[3];
        int experience = (int) emp[4];

        double bonus = 0;

        switch (type) {
            case "CHEF DE PROJET" -> {
                bonus = salaireBase * 0.2;
                if (experience > 3) bonus *= 1.3;
            }
            case "DEVELOPPEUR" -> {
                // les développeurs n’ont pas de bonus selon les règles actuelles
                bonus = 0;
            }
            case "STAGIAIRE" -> bonus = 0;
            default -> bonus = 0;
        }
        return bonus;
    }

    private Object[] rechercherEmployeParId(String id) {
        for (Object[] e : employes) {
            if (e[0].equals(id)) {
                return e;
            }
        }
        return null;
    }


}



