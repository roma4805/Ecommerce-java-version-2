package com.ecommerce.model;

import com.ecommerce.enums.ModePaiement;
import com.ecommerce.enums.StatutPaiement;

/**
 * Représente un paiement et son statut.
 */
public class Paiement {

    private final double montant;
    private final ModePaiement mode;
    private StatutPaiement statut = StatutPaiement.EN_ATTENTE;

    /** Crée un paiement avec un montant positif ou nul et un mode obligatoire. */
    public Paiement(double montant, ModePaiement mode) {
        if (montant < 0 || mode == null) {
            throw new IllegalArgumentException("Montant ou mode invalide");
        }
        this.montant = montant;
        this.mode = mode;
    }

    /** Simule l'approbation du paiement. */
    public void effectuerPaiement() {
        statut = StatutPaiement.PAYE;
    }

    /** Rembourse uniquement un paiement déjà payé. */
    public void rembourser() {
        if (statut != StatutPaiement.PAYE) {
            throw new IllegalStateException("Seul un paiement paye peut etre rembourse");
        }
        statut = StatutPaiement.ANNULE;
    }

    /** Retourne l'état actuel du paiement. */
    public StatutPaiement verifierStatut() {
        return statut;
    }

    public double getMontant() { return montant; }
    public ModePaiement getMode() { return mode; }
}
