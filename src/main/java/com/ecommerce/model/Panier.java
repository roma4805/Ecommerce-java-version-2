package com.ecommerce.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Panier géré avec une Map produit -> quantité. */
public class Panier {

    /** Classe imbriquée statique : représente une ligne du panier. */
    public static class LignePanier {
        private final Produit produit;
        private final int quantite;

        public LignePanier(Produit produit, int quantite) {
            this.produit = produit;
            this.quantite = quantite;
        }

        public Produit getProduit() { return produit; }
        public int getQuantite() { return quantite; }

        @Override
        public String toString() {
            return produit.getNom() + " x " + quantite;
        }
    }

    private final Map<Produit, Integer> produits = new LinkedHashMap<>();

    /** Ajoute une quantité à un produit ou cumule une quantité déjà présente. */
    public void ajouterProduit(Produit produit, int quantite) {
        if (produit == null || quantite <= 0) {
            throw new IllegalArgumentException("Produit invalide ou quantite incorrecte");
        }
        produits.merge(produit, quantite, Integer::sum);
    }

    public void retirerProduit(Produit produit) {
        produits.remove(produit);
    }

    /** Retire une partie de la quantité d'un produit. */
    public void retirerProduit(Produit produit, int quantite) {
        if (!produits.containsKey(produit) || quantite <= 0) {
            return;
        }
        int restante = produits.get(produit) - quantite;
        if (restante <= 0) {
            produits.remove(produit);
        } else {
            produits.put(produit, restante);
        }
    }

    /** Calcule le total avec une opération terminale Stream. */
    public double calculerTotal() {
        return produits.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrix() * e.getValue())
                .sum();
    }

    public List<LignePanier> getLignes() {
        List<LignePanier> lignes = new ArrayList<>();
        produits.forEach((produit, quantite) ->
                lignes.add(new LignePanier(produit, quantite)));
        return lignes;
    }

    public void vider() {
        produits.clear();
    }

    /** Indique si aucune ligne n'est présente dans le panier. */
    public boolean estVide() {
        return produits.isEmpty();
    }
}
