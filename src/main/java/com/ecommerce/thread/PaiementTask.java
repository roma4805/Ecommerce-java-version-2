package com.ecommerce.thread;

/**
 * Tâche de paiement exécutée par un thread.
 * implements Runnable permet de passer cette tâche à un ExecutorService.
 */
public class PaiementTask implements Runnable {

    private final int numero;

    public PaiementTask(int numero) {
        this.numero = numero;
    }

    @Override
    public void run() {
        // Simulation courte de la réponse de la banque.
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("Paiement " + numero + " traite par "
                + Thread.currentThread().getName());
    }
}
