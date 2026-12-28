package com.ecommerce.thread;

import com.ecommerce.model.Livraison;

/**
 * Thread qui avance automatiquement une livraison.
 * extends Thread permet de mettre l'exécution dans la méthode run().
 */
public class LivraisonThread extends Thread {

    private final Livraison livraison;

    public LivraisonThread(Livraison livraison) {
        this.livraison = livraison;
    }

    @Override
    public void run() {
        // Tant que le statut n'est pas LIVREE, on avance puis on attend.
        while (livraison.getStatut().ordinal() < 3) {
            livraison.avancer();
            System.out.println("Livraison : " + livraison.getStatut());
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
