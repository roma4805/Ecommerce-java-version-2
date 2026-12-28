package com.ecommerce.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Services de fichiers Dev 3 : flux caractères, flux octets et API NIO.2.
 */
public class FichierService {

    /** Exporte les lignes dans un fichier CSV avec BufferedWriter. */
    public void exporterCsv(Path fichier, List<String[]> lignes) throws Exception {
        Files.createDirectories(fichier.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(fichier, StandardCharsets.UTF_8)) {
            for (String[] ligne : lignes) {
                writer.write(String.join(",", ligne));
                writer.newLine();
            }
        }
    }

    /** Lit un fichier texte ligne par ligne avec BufferedReader. */
    public void lireCsv(Path fichier) throws Exception {
        try (BufferedReader reader = Files.newBufferedReader(fichier, StandardCharsets.UTF_8)) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                System.out.println("CSV : " + ligne);
            }
        }
    }

    /** Copie un fichier octet par octet avec les flux FileInputStream/FileOutputStream. */
    public void copierOctets(Path source, Path destination) throws Exception {
        Files.createDirectories(destination.getParent());
        try (FileInputStream input = new FileInputStream(source.toFile());
             FileOutputStream output = new FileOutputStream(destination.toFile())) {
            byte[] tampon = new byte[1024];
            int lus;
            while ((lus = input.read(tampon)) != -1) {
                output.write(tampon, 0, lus);
            }
        }
    }

    /** Affiche les informations NIO.2 du fichier. */
    public void afficherInfos(Path fichier) throws Exception {
        System.out.println("Existe : " + Files.exists(fichier));
        if (Files.exists(fichier)) {
            System.out.println("Taille : " + Files.size(fichier) + " octets");
        }
    }
}
