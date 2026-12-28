package com.ecommerce.service;

import com.ecommerce.thread.PaiementTask;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Soumet plusieurs tâches de paiement à un pool fixe de 3 threads.
 */
public class TraitementPaiementsService {

    /** Programme les paiements puis arrête proprement le pool. */
    public void traiter(List<PaiementTask> paiements) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            for (PaiementTask paiement : paiements) {
                executor.submit(paiement);
            }
        } finally {
            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.SECONDS);
        }
    }

    /** Crée une liste simple de tâches de paiement. */
    public List<PaiementTask> creerPaiements(int nombre) {
        List<PaiementTask> paiements = new ArrayList<>();
        for (int i = 1; i <= nombre; i++) {
            paiements.add(new PaiementTask(i));
        }
        return paiements;
    }
}
