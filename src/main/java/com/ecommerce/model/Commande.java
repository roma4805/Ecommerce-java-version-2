package com.ecommerce.model;

import com.ecommerce.enums.StatutCommande;
import com.ecommerce.exception.PanierVideException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Commande contenant ses lignes et son statut. */
public class Commande {

    /** Classe interne : elle utilise l'instance Commande courante pour créer la facture. */
    public class Facture {

        public double calculerTotal() {
            return Commande.this.calculerTotal();
        }

        public String afficher() {
            return "Facture - commande #" + id + " - total : " + calculerTotal() + " DH";
        }
    }

    private static long compteur = 1;

    private final long id;
    private final Client client;
    private final List<LigneCommande> lignes;
    private StatutCommande statut;

    /** Construit une commande à partir d'un panier. */
    public Commande(Client client, Panier panier) {
        if (panier == null || panier.estVide()) {
            throw new PanierVideException("Impossible de creer une commande avec un panier vide");
        }
        this.id = compteur++;
        this.client = client;
        this.lignes = new ArrayList<>();
        for (Panier.LignePanier ligne : panier.getLignes()) {
            lignes.add(new LigneCommande(ligne.getProduit().getNom(),
                    ligne.getQuantite(), ligne.getProduit().getPrix()));
        }
        this.statut = StatutCommande.EN_ATTENTE;
    }

    /** Construit une commande à partir de lignes déjà préparées. */
    public Commande(Client client, List<LigneCommande> lignes) {
        if (lignes == null || lignes.isEmpty()) {
            throw new PanierVideException("Impossible de creer une commande sans lignes");
        }
        this.id = compteur++;
        this.client = client;
        this.lignes = new ArrayList<>(lignes);
        this.statut = StatutCommande.EN_ATTENTE;
    }

    public void confirmer() {
        statut = StatutCommande.CONFIRMEE;
    }

    public void annuler() {
        statut = StatutCommande.ANNULEE;
    }

    /** Calcule le total avec un Stream sur les lignes. */
    public double calculerTotal() {
        return lignes.stream().mapToDouble(LigneCommande::sousTotal).sum();
    }

    /** Crée une facture liée à cette commande : utilisation d'une classe interne. */
    public Facture creerFacture() {
        return new Facture();
    }

    public long getId() { return id; }
    public Client getClient() { return client; }
    public List<LigneCommande> getLignes() { return Collections.unmodifiableList(lignes); }
    public StatutCommande getStatut() { return statut; }
}
