package com.ecommerce.model;

import com.ecommerce.enums.StatutLivraison;

/**
 * Gère la progression d'une livraison.
 */
public class Livraison {

    private StatutLivraison statut = StatutLivraison.EN_PREPARATION;

    /** Passe directement en expédition si la préparation vient de commencer. */
    public void expedier() {
        if (statut == StatutLivraison.EN_PREPARATION) {
            statut = StatutLivraison.EXPEDIEE;
        }
    }

    /** Avance d'une étape jusqu'à l'état LIVREE. */
    public void avancer() {
        statut = switch (statut) {
            case EN_PREPARATION -> StatutLivraison.EXPEDIEE;
            case EXPEDIEE -> StatutLivraison.EN_COURS;
            case EN_COURS -> StatutLivraison.LIVREE;
            case LIVREE -> StatutLivraison.LIVREE;
        };
    }

    public StatutLivraison getStatut() {
        return statut;
    }
}
