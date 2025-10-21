package com.logonedigital.gestionmagasin;
import java.util.Scanner;

public class Main{
    private static Scanner scanner = new Scanner(System.in);
    private static Produit[] produits = new Produit[100];
    private static int nombreProduits = 0;
    private static Magasin[] magasins = new Magasin[10];
    private static int nombreMagasins = 0;

    public static void main(String[] args) {
        System.out.println("=== PROSIT 2 - GESTION DE MAGASINS ===");
        System.out.println("=== logonedigital-itsolutions ===\n");
        System.out.println(" Module de gestion des magasins avec encapsulation");

        int choix;

        do {
            afficherMenu();
            System.out.print("Votre choix : ");
            choix = scanner.nextInt();
            scanner.nextLine(); // Vider le buffer

            switch (choix) {
                case 1:
                    creerProduit();
                    break;
                case 2:
                    creerMagasin();
                    break;
                case 3:
                    ajouterProduitAuMagasin();
                    break;
                case 4:
                    afficherMagasin();
                    break;
                case 5:
                    afficherNombreTotalProduits();
                    break;
                case 6:
                    testerEncapsulation();
                    break;
                case 0:
                    System.out.println("Merci d'avoir utilisé le programme Prosit 2 !");
                    break;
                default:
                    System.out.println(" Choix invalide !");
            }

            System.out.println();
        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println("=== MENU GESTION MAGASINS ===");
        System.out.println("1. Créer un produit");
        System.out.println("2. Créer un magasin");
        System.out.println("3. Ajouter un produit à un magasin");
        System.out.println("4. Afficher un magasin");
        System.out.println("5. Afficher le nombre total de produits");
        System.out.println("6. Tester l'encapsulation");
        System.out.println("0. Quitter");
        System.out.println("=============================");
    }

    /**
     * Crée un nouveau produit avec encapsulation
     */
    private static void creerProduit() {
        System.out.println("\n=== CRÉATION D'UN PRODUIT ===");

        System.out.print("ID du produit : ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Libellé : ");
        String libelle = scanner.nextLine();

        System.out.print("Marque : ");
        String marque = scanner.nextLine();

        System.out.print("Prix : ");
        double prix = scanner.nextDouble();

        // Création du produit avec validation du prix
        Produit nouveauProduit = new Produit(id, libelle, marque, prix);
        produits[nombreProduits] = nouveauProduit;
        nombreProduits++;

        System.out.println(" Produit créé avec succès !");
    }

    /**
     * Crée un nouveau magasin
     */
    private static void creerMagasin() {
        System.out.println("\n=== CRÉATION D'UN MAGASIN ===");

        System.out.print("ID du magasin : ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Adresse du magasin : ");
        String adresse = scanner.nextLine();

        Magasin nouveauMagasin = new Magasin(id, adresse);
        magasins[nombreMagasins] = nouveauMagasin;
        nombreMagasins++;

        System.out.println(" Magasin créé avec succès !");
    }

    /**
     * Ajoute un produit à un magasin
     */
    private static void ajouterProduitAuMagasin() {
        if (nombreMagasins == 0) {
            System.out.println(" Aucun magasin disponible. Créez d'abord un magasin.");
            return;
        }

        if (nombreProduits == 0) {
            System.out.println(" Aucun produit disponible. Créez d'abord des produits.");
            return;
        }

        System.out.println("\n=== AJOUT D'UN PRODUIT À UN MAGASIN ===");

        // Afficher les magasins disponibles
        System.out.println("Magasins disponibles :");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin ID: " + magasins[i].getIdentifiant() +
                    " - " + magasins[i].getAdresse());
        }

        System.out.print("Choisir un magasin (numéro) : ");
        int choixMagasin = scanner.nextInt() - 1;

        if (choixMagasin < 0 || choixMagasin >= nombreMagasins) {
            System.out.println(" Choix de magasin invalide !");
            return;
        }

        // Afficher les produits disponibles
        System.out.println("Produits disponibles :");
        for (int i = 0; i < nombreProduits; i++) {
            System.out.println((i + 1) + ". " + produits[i].getLibelle() +
                    " (" + produits[i].getMarque() + ") - " +
                    produits[i].getPrix() + " DT");
        }

        System.out.print("Choisir un produit (numéro) : ");
        int choixProduit = scanner.nextInt() - 1;

        if (choixProduit < 0 || choixProduit >= nombreProduits) {
            System.out.println(" Choix de produit invalide !");
            return;
        }

        // Ajouter le produit au magasin
        magasins[choixMagasin].ajouterProduit(produits[choixProduit]);
    }

    /**
     * Affiche les caractéristiques d'un magasin
     */
    private static void afficherMagasin() {
        if (nombreMagasins == 0) {
            System.out.println(" Aucun magasin disponible.");
            return;
        }

        System.out.println("\n=== AFFICHAGE D'UN MAGASIN ===");

        System.out.println("Magasins disponibles :");
        for (int i = 0; i < nombreMagasins; i++) {
            System.out.println((i + 1) + ". Magasin ID: " + magasins[i].getIdentifiant());
        }

        System.out.print("Choisir un magasin (numéro) : ");
        int choix = scanner.nextInt() - 1;

        if (choix >= 0 && choix < nombreMagasins) {
            magasins[choix].afficherCaracteristiques();
        } else {
            System.out.println(" Choix invalide !");
        }
    }

    /**
     * Affiche le nombre total de produits créés
     */
    private static void afficherNombreTotalProduits() {
        System.out.println("\n=== NOMBRE TOTAL DE PRODUITS ===");
        System.out.println("Nombre total de produits créés : " + Produit.getNombreTotalProduits());
    }

    /**
     * Teste l'encapsulation et la validation du prix
     */
    private static void testerEncapsulation() {
        System.out.println("\n=== TEST ENCAPSULATION ===");

        // Test de validation du prix
        Produit testProduit = new Produit(999, "Produit Test", "TestMarque");

        System.out.println("1. Test avec prix valide (10.5) :");
        testProduit.setPrix(10.5);
        System.out.println("   Prix actuel : " + testProduit.getPrix());

        System.out.println("2. Test avec prix invalide (-5.0) :");
        testProduit.setPrix(-5.0);
        System.out.println("   Prix actuel : " + testProduit.getPrix() + " (n'a pas changé)");

        System.out.println(" L'encapsulation protège les attributs !");
    }
}