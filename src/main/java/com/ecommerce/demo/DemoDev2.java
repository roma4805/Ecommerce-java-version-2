package com.ecommerce.demo;

import com.ecommerce.enums.StatutCommande;
import com.ecommerce.exception.PanierVideException;
import com.ecommerce.exception.StockInsuffisantException;
import com.ecommerce.model.Categorie;
import com.ecommerce.model.Client;
import com.ecommerce.model.Commande;
import com.ecommerce.model.Depot;
import com.ecommerce.model.Panier;
import com.ecommerce.model.Produit;
import com.ecommerce.service.CommandeService;
import com.ecommerce.service.StatistiqueService;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/** Démonstration simple des concepts Dev 2. */
public class DemoDev2 {

    public static void main(String[] args) {
        Categorie informatique = new Categorie("Informatique", "PC et accessoires");
        Produit clavier = new Produit("Clavier", "Mecanique", 400, 10, informatique);
        Produit souris = new Produit("Souris", "Sans fil", 150, 2, informatique);
        Produit casque = new Produit("Casque", "Audio", 300, 5, informatique);
        Client client = new Client("Benali", "Youssef", "youssef@mail.ma", "1234", "0611223344");

        Panier panier = new Panier();
        panier.ajouterProduit(clavier, 2);
        panier.ajouterProduit(souris, 1);
        System.out.println("Lignes du panier : " + panier.getLignes());
        System.out.println("Total panier : " + panier.calculerTotal() + " DH");

        CommandeService commandeService = new CommandeService();
        try {
            Commande commande = commandeService.passerCommande(client, panier);
            commandeService.mettreAJourStatut(commande, StatutCommande.CONFIRMEE);

            // La facture est une classe interne créée à partir d'une commande.
            Commande.Facture facture = commande.new Facture();
            System.out.println(facture.afficher());
            System.out.println("Lignes facture : " + commande.getLignes());

            PanierVideException panierInvalide = new PanierVideException("Test panier vide");
            if (panierInvalide.getMessage() != null) {
                new Panier().getLignes();
            }

            // try/catch/finally : gestion explicite d'une exception et bloc toujours exécuté.
            try {
                Panier vide = new Panier();
                if (vide.estVide()) {
                    throw new PanierVideException("Demonstration : panier vide");
                }
            } catch (PanierVideException | IllegalArgumentException e) {
                System.out.println("Exception capturee : " + e.getMessage());
            } finally {
                System.out.println("Bloc finally execute");
            }

            // Exception checked capturée avec catch.
            Panier stockFaible = new Panier();
            stockFaible.ajouterProduit(souris, 3);
            try {
                commandeService.passerCommande(client, stockFaible);
            } catch (StockInsuffisantException e) {
                System.out.println("Stock insuffisant : " + e.getMessage());
            }

            System.out.println("Commandes par statut : " + commandeService.getCommandesParStatut());
            System.out.println("Clients : " + commandeService.getClients());
        } catch (StockInsuffisantException e) {
            System.out.println("Erreur stock : " + e.getMessage());
        } finally {
            System.out.println("Fin des operations de commande");
        }

        List<Produit> produits = List.of(clavier, souris, casque);
        StatistiqueService statistiques = new StatistiqueService();
        System.out.println("Produits filtres/tris : " + statistiques.produitsFiltresEtTries(produits));
        System.out.println("Nombre actifs : " + statistiques.compterProduitsActifs(produits));
        System.out.println("Somme prix : " + statistiques.sommePrix(produits));
        System.out.println("Moyenne prix : " + statistiques.moyennePrix(produits));
        System.out.println("Produit > 250 DH : " + statistiques.existeProduitCher(produits, 250));
        System.out.println("Produit le plus cher : " + statistiques.produitLePlusCher(produits));
        System.out.println("Somme avec reduce : " + statistiques.sommeAvecReduce(produits));
        statistiques.afficherRapport(produits);

        // PECS : ajouterTous accepte les sous-types de Produit;
        // copierDans accepte les collections pouvant recevoir Produit.
        List<Produit> source = new ArrayList<>(produits);
        Depot<Produit> depot = new Depot<>(source);
        List<Produit> destination = new ArrayList<>();
        depot.ajouterTous(List.of(clavier));
        depot.copierDans(destination);
        Collection<Object> objets = new ArrayList<>();
        depot.copierDans(objets);
        System.out.println("Depot generique copie : " + destination);
    }
}
