package com.example.listdepays;

public class Pays {
    private int _id;
    private String nom;
    private int population;
    private int image;

    // Constructeur par défaut
    public Pays() {
    }

    // Constructeur avec paramètres
    public Pays(String nom, int population, int image) {
        this.nom = nom;
        this.population = population;
        this.image = image;
    }

    // Constructeur complet
    public Pays(int _id, String nom, int population, int image) {
        this._id = _id;
        this.nom = nom;
        this.population = population;
        this.image = image;
    }

    // Getters et Setters
    public int get_id() {
        return _id;
    }

    public void set_id(int _id) {
        this._id = _id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return nom + " - Population: " + population + " millions";
    }
}