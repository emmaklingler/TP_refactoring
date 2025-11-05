package org.iut.refactoring.domain;

public class Employe {
    private final String id;
    private String type;
    private String nom;
    private double salaireBase;
    private int experience;
    private String division;

    public Employe(String id, String type, String nom, double salaireBase, int experience, String division) {
        this.id = id;
        this.type = type;
        this.nom = nom;
        this.salaireBase = salaireBase;
        this.experience = experience;
        this.division = division;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public String getNom() { return nom; }
    public double getSalaireBase() { return salaireBase; }
    public int getExperience() { return experience; }
    public String getDivision() { return division; }

    public void setType(String nouveauType) { this.type = nouveauType; }
}
