package com.ecommerce.demo;

import com.ecommerce.enums.ModePaiement;
import com.ecommerce.model.Client;
import com.ecommerce.model.Livraison;
import com.ecommerce.model.Paiement;
import com.ecommerce.service.FichierService;
import com.ecommerce.service.GestionStock;
import com.ecommerce.service.SauvegardeService;
import com.ecommerce.service.TraitementPaiementsService;
import com.ecommerce.thread.LivraisonThread;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Démonstration simple des concepts Dev 3.
 */
public class DemoDev3 {

    public static void main(String[] args) {
        try {
            // Paiement : effectuer puis éventuellement rembourser.
            Paiement paiement = new Paiement(950, ModePaiement.CARTE_BANCAIRE);
            paiement.effectuerPaiement();
            System.out.println("Paiement : " + paiement.verifierStatut());
            paiement.rembourser();
            System.out.println("Paiement apres remboursement : " + paiement.verifierStatut());

            Livraison livraison = new Livraison();
            LivraisonThread livraisonThread = new LivraisonThread(livraison);
            livraisonThread.start();
            livraisonThread.join();

            // Fichiers : export CSV, lecture, copie octets et informations NIO.2.
            Path dossier = Path.of("data", "dev3");
            Path csv = dossier.resolve("clients.csv");
            Path copie = dossier.resolve("clients-copie.csv");
            FichierService fichiers = new FichierService();
            fichiers.exporterCsv(csv, List.of(
                    new String[]{"Nom", "Email"},
                    new String[]{"Youssef", "youssef@mail.ma"},
                    new String[]{"Sara", "sara@mail.ma"}));
            fichiers.lireCsv(csv);
            fichiers.afficherInfos(csv);
            fichiers.copierOctets(csv, copie);
            fichiers.afficherInfos(copie);

            // Sérialisation : transient fait revenir le mot de passe à null.
            List<Client> clients = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                clients.add(new Client("Nom" + i, "Prenom" + i,
                        "client" + i + "@mail.ma", "secret" + i, "06000000" + i));
            }

            SauvegardeService sauvegarde = new SauvegardeService();
            Path sauvegardeClients = dossier.resolve("clients.ser");
            sauvegarde.sauvegarderClients(clients, sauvegardeClients);
            List<Client> clientsRelus = sauvegarde.lireClients(sauvegardeClients);
            System.out.println("Clients relus : " + clientsRelus.size());
            System.out.println("Mot de passe apres lecture : " + clientsRelus.get(0).getMotDePasse());

            new TraitementPaiementsService()
                    .traiter(new TraitementPaiementsService().creerPaiements(5));

            // Dix achats concurrents pour cinq écrans : cinq achats doivent réussir.
            GestionStock stockSynchronise = new GestionStock(5);
            AtomicInteger achatsSynchronises = new AtomicInteger();
            lancerAchats(stockSynchronise, true, achatsSynchronises);
            System.out.println("Achats synchronises reussis : " + achatsSynchronises.get());

            GestionStock stockLock = new GestionStock(5);
            AtomicInteger achatsLock = new AtomicInteger();
            lancerAchats(stockLock, false, achatsLock);
            System.out.println("Achats avec Lock reussis : " + achatsLock.get());
        } catch (Exception e) {
            System.out.println("Erreur Dev 3 : " + e.getMessage());
        }
    }

    /** Lance 10 threads et compte les achats réussis. */
    private static void lancerAchats(GestionStock stock, boolean synchronise,
                                     AtomicInteger achatsReussis) throws InterruptedException {
        Thread[] clients = new Thread[10];
        for (int i = 0; i < clients.length; i++) {
            clients[i] = new Thread(() -> {
                boolean achete = synchronise
                        ? stock.acheterSynchronise()
                        : stock.acheterAvecLock();
                if (achete) {
                    achatsReussis.incrementAndGet();
                }
            });
            clients[i].start();
        }
        for (Thread client : clients) {
            client.join();
        }
    }
}
