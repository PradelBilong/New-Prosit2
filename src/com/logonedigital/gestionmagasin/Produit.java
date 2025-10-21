package com.logonedigital.gestionmagasin;

public class Produit {
    // Attributs PRIVÉS pour l'encapsulation
    private int identifiant;
    private String libelle;
    private String marque;
    private double prix;

    // Compteur statique pour le nombre total de produits
    private static int nombreTotalProduits = 0;

    // === CONSTRUCTEURS ===

    public Produit() {
        nombreTotalProduits++;
    }

    public Produit(int identifiant, String libelle, String marque) {
        this();
        this.identifiant = identifiant;
        this.libelle = libelle;
        this.marque = marque;
    }

    public Produit(int identifiant, String libelle, String marque, double prix) {
        this(identifiant, libelle, marque);
        this.setPrix(prix); // Utilisation du setter pour la validation
    }

    // === GETTERS ET SETTERS ===

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getPrix() {
        return prix;
    }

    /**
     * Setter avec validation - le prix ne doit pas être négatif
     */
    public void setPrix(double prix) {
        if (prix >= 0) {
            this.prix = prix;
        } else {
            System.out.println("❌ Erreur : Le prix ne peut pas être négatif !");
        }
    }

    // === METHODE STATIQUE ===

    /**
     * Retourne le nombre total de produits créés
     */
    public static int getNombreTotalProduits() {
        return nombreTotalProduits;
    }

    // === METHODE D'AFFICHAGE ===

    public void afficher() {
        System.out.println("- " + libelle + " (" + marque + ") - Prix: " + prix + " DT");
    }
}