package com.ecommerce.model;

/** Record immuable représentant une ligne de commande. */
public record LigneCommande(String nomProduit, int quantite, double prix) {

    /** Constructeur compact : valide les valeurs dès la création. */
    public LigneCommande {
        if (nomProduit == null || nomProduit.isBlank()) {
            throw new IllegalArgumentException("Le nom du produit est obligatoire");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantite doit etre positive");
        }
        if (prix < 0) {
            throw new IllegalArgumentException("Le prix doit etre positif");
        }
    }

    /** Sous-total de cette ligne. */
    public double sousTotal() {
        return quantite * prix;
    }
}
