package com.ecommerce.service;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Exemple de protection d'un stock avec synchronized et avec ReentrantLock.
 */
public class GestionStock {

    private int stockSynchronized;
    private int stockLock;
    private final Lock lock = new ReentrantLock();

    public GestionStock(int stock) {
        this.stockSynchronized = stock;
        this.stockLock = stock;
    }

    /** synchronized protège tout le bloc de mise à jour du stock. */
    public synchronized boolean acheterSynchronise() {
        if (stockSynchronized <= 0) {
            return false;
        }
        stockSynchronized--;
        return true;
    }

    /** ReentrantLock protège aussi la lecture et la modification du stock. */
    public boolean acheterAvecLock() {
        lock.lock();
        try {
            if (stockLock <= 0) {
                return false;
            }
            stockLock--;
            return true;
        } finally {
            // unlock est appelé dans finally pour libérer le verrou dans tous les cas.
            lock.unlock();
        }
    }

    public int getStockSynchronized() {
        return stockSynchronized;
    }

    public int getStockLock() {
        return stockLock;
    }
}
