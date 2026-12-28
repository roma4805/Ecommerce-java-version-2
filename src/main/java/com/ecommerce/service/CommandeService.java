package com.ecommerce.service;

import com.ecommerce.enums.StatutCommande;
import com.ecommerce.exception.PanierVideException;
import com.ecommerce.exception.StockInsuffisantException;
import com.ecommerce.model.Client;
import com.ecommerce.model.Commande;
import com.ecommerce.model.LigneCommande;
import com.ecommerce.model.Panier;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Service qui passe les commandes et les organise par statut. */
public class CommandeService {

    // EnumMap est adapté à une clé de type énumération.
    private final Map<StatutCommande, List<Commande>> commandesParStatut = new EnumMap<>(StatutCommande.class);
    // HashSet évite les doublons de clients.
    private final Set<Client> clients = new HashSet<>();

    public CommandeService() {
        for (StatutCommande statut : StatutCommande.values()) {
            commandesParStatut.put(statut, new ArrayList<>());
        }
    }

    /** Vérifie le stock puis crée et enregistre la commande. */
    public Commande passerCommande(Client client, Panier panier)
            throws StockInsuffisantException {
        if (panier == null || panier.estVide()) {
            throw new PanierVideException("Le panier est vide");
        }

        for (Panier.LignePanier ligne : panier.getLignes()) {
            if (!ligne.getProduit().verifierStock(ligne.getQuantite())) {
                throw new StockInsuffisantException(
                        "Stock insuffisant pour " + ligne.getProduit().getNom());
            }
        }

        for (Panier.LignePanier ligne : panier.getLignes()) {
            ligne.getProduit().diminuerStock(ligne.getQuantite());
        }

        List<LigneCommande> lignes = panier.getLignes().stream()
                .map(ligne -> new LigneCommande(ligne.getProduit().getNom(),
                        ligne.getQuantite(), ligne.getProduit().getPrix()))
                .toList();
        Commande commande = new Commande(client, lignes);
        ajouterCommande(commande);
        clients.add(client);
        return commande;
    }

    public void ajouterCommande(Commande commande) {
        commandesParStatut.get(commande.getStatut()).add(commande);
    }

    public void mettreAJourStatut(Commande commande, StatutCommande nouveauStatut) {
        if (commande.getStatut() == nouveauStatut) {
            return;
        }
        commandesParStatut.get(commande.getStatut()).remove(commande);
        if (nouveauStatut == StatutCommande.CONFIRMEE) {
            commande.confirmer();
        } else if (nouveauStatut == StatutCommande.ANNULEE) {
            commande.annuler();
        } else {
            throw new UnsupportedOperationException(
                    "Utilisez confirmer() ou annuler() pour changer le statut");
        }
        commandesParStatut.get(commande.getStatut()).add(commande);
    }

    /** Map des commandes indexées par leur statut. */
    public Map<StatutCommande, List<Commande>> getCommandesParStatut() {
        return commandesParStatut;
    }

    /** Ensemble des clients ayant passé une commande. */
    public Set<Client> getClients() {
        return clients;
    }
}
