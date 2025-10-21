package com.logonedigital.gestionmagasin;

public class Magasin {
    // Attributs du magasin
    private int identifiant;
    private String adresse;
    private final int capaciteMax = 50; // Capacité fixe de 50 produits
    private Produit[] produits;
    private int nombreProduitsActuels;

    // === CONSTRUCTEUR ===

    public Magasin(int identifiant, String adresse) {
        this.identifiant = identifiant;
        this.adresse = adresse;
        this.produits = new Produit[capaciteMax];
        this.nombreProduitsActuels = 0;
    }

    // === GETTERS ET SETTERS ===

    public int getIdentifiant() {
        return identifiant;
    }

    public void setIdentifiant(int identifiant) {
        this.identifiant = identifiant;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getNombreProduitsActuels() {
        return nombreProduitsActuels;
    }

    // === METHODES DE GESTION ===

    /**
     * Ajoute un nouveau produit au magasin
     * Vérifie la capacité maximale (50 produits)
     */
    public boolean ajouterProduit(Produit produit) {
        if (nombreProduitsActuels < capaciteMax) {
            produits[nombreProduitsActuels] = produit;
            nombreProduitsActuels++;
            System.out.println("✅ Produit ajouté avec succès !");
            return true;
        } else {
            System.out.println("❌ Capacité maximale atteinte ! Impossible d'ajouter le produit.");
            return false;
        }
    }

    /**
     * Affiche les caractéristiques du magasin et ses produits
     */
    public void afficherCaracteristiques() {
        System.out.println("\n=== CARACTÉRISTIQUES DU MAGASIN ===");
        System.out.println("ID: " + identifiant);
        System.out.println("Adresse: " + adresse);
        System.out.println("Capacité: " + nombreProduitsActuels + "/" + capaciteMax);
        System.out.println("=== PRODUITS DU MAGASIN ===");

        if (nombreProduitsActuels == 0) {
            System.out.println("Aucun produit dans le magasin.");
        } else {
            for (int i = 0; i < nombreProduitsActuels; i++) {
                produits[i].afficher();
            }
        }
        System.out.println("===============================");
    }
}