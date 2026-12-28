package com.ecommerce.service;

import com.ecommerce.enums.StatutCommande;
import com.ecommerce.model.Commande;
import com.ecommerce.model.LigneCommande;
import com.ecommerce.model.Produit;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Exemples simples d'opérations intermédiaires et terminales sur les Streams. */
public class StatistiqueService {

    /** filter, sorted, distinct, limit : opérations intermédiaires; toList : terminale. */
    public List<Produit> produitsFiltresEtTries(List<Produit> produits) {
        return produits.stream()
                .filter(Produit::isActif)
                .filter(produit -> produit.getPrix() > 0)
                .sorted(Comparator.comparing(Produit::getPrix))
                .distinct()
                .limit(10)
                .toList();
    }

    /** count : opération terminale qui compte les éléments filtrés. */
    public long compterProduitsActifs(List<Produit> produits) {
        return produits.stream().filter(Produit::isActif).count();
    }

    /** sum : calcul d'une somme sur les valeurs numériques. */
    public double sommePrix(List<Produit> produits) {
        return produits.stream().mapToDouble(Produit::getPrix).sum();
    }

    /** average : calcul de la moyenne. */
    public double moyennePrix(List<Produit> produits) {
        return produits.stream().mapToDouble(Produit::getPrix).average().orElse(0);
    }

    /** anyMatch : indique si au moins un produit respecte le critère. */
    public boolean existeProduitCher(List<Produit> produits, double seuil) {
        return produits.stream().anyMatch(produit -> produit.getPrix() > seuil);
    }

    /** max : recherche du produit ayant le prix maximal. */
    public Produit produitLePlusCher(List<Produit> produits) {
        return produits.stream().max(Comparator.comparing(Produit::getPrix)).orElse(null);
    }

    /** reduce : accumulation des prix en une seule valeur. */
    public double sommeAvecReduce(List<Produit> produits) {
        return produits.stream()
                .map(Produit::getPrix)
                .reduce(0.0, Double::sum);
    }

    /** groupingBy : groupe les commandes selon leur statut. */
    public Map<StatutCommande, List<Commande>> grouperCommandes(List<Commande> commandes) {
        return commandes.stream().collect(Collectors.groupingBy(Commande::getStatut));
    }

    /** flatMap passe de chaque commande à toutes ses lignes de commande. */
    public List<String> nomsDeProduitsCommandes(List<Commande> commandes) {
        return commandes.stream()
                .flatMap(commande -> commande.getLignes().stream())
                .map(LigneCommande::nomProduit)
                .distinct()
                .sorted()
                .toList();
    }

    /** Classe locale créée dans une méthode : utile pour construire les lignes du rapport. */
    public void afficherRapport(List<Produit> produits) {
        class LigneRapport {
            private final String nom;
            private final double prix;

            LigneRapport(String nom, double prix) {
                this.nom = nom;
                this.prix = prix;
            }

            @Override
            public String toString() {
                return nom + " : " + prix + " DH";
            }
        }

        produits.stream()
                .map(produit -> new LigneRapport(produit.getNom(), produit.getPrix()))
                .forEach(System.out::println);

        DoubleSummaryStatistics statistiques =
                produits.stream().mapToDouble(Produit::getPrix).summaryStatistics();
        System.out.println("Prix - min: " + statistiques.getMin()
                + ", max: " + statistiques.getMax()
                + ", moyenne: " + statistiques.getAverage());
    }
}
