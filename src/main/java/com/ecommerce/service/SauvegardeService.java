package com.ecommerce.service;

import com.ecommerce.model.Client;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Sauvegarde des clients avec les flux de sérialisation Java.
 */
public class SauvegardeService {

    /** Sérialise une liste de clients dans un fichier. */
    public void sauvegarderClients(List<Client> clients, Path fichier) throws Exception {
        Files.createDirectories(fichier.getParent());
        try (ObjectOutputStream output =
                     new ObjectOutputStream(Files.newOutputStream(fichier))) {
            output.writeObject(clients);
        }
    }

    /** Désérialise une liste de clients depuis un fichier. */
    @SuppressWarnings("unchecked")
    public List<Client> lireClients(Path fichier) throws Exception {
        try (ObjectInputStream input =
                     new ObjectInputStream(Files.newInputStream(fichier))) {
            return (List<Client>) input.readObject();
        }
    }
}
