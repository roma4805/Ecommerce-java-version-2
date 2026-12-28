package com.ecommerce.model;

import java.io.Serializable;

/**
 * CONCEPTS : classe abstraite, sealed class, encapsulation.
 *
 * - abstract : on ne peut pas faire "new Utilisateur(...)".
 * - sealed ... permits : seules Client et Administrateur peuvent heriter.
 * - tous les attributs sont private : on y accede par des getters/setters.
 */
public sealed abstract class Utilisateur implements Affichable, Serializable
        permits Client, Administrateur {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    // transient : ce champ n'est pas sauvegardé lors de la sérialisation.
    private transient String motDePasse;   
    private String telephone;

    protected Utilisateur(String nom, String prenom, String email, String motDePasse, String telephone) {
        this.nom = nom;
        this.prenom = prenom;
        setEmail(email);
        this.motDePasse = motDePasse;
        this.telephone = telephone;
    }

    /** Methode abstraite : chaque sous-classe doit l'ecrire. */
    public abstract String getRole();

    public boolean seConnecter(String email, String motDePasse) {
        return this.email.equals(email) && motDePasse.equals(this.motDePasse);
    }

    public void seDeconnecter() {
        System.out.println(prenom + " est deconnecte");
    }

    @Override
    public String afficher() {
        return getRole() + " : " + prenom + " " + nom + " (" + email + ")";
    }

    // ---------- Getters / setters ----------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getMotDePasse() { return motDePasse; }
    public String getTelephone() { return telephone; }

    /** Encapsulation : le setter refuse une valeur incorrecte. */
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide : " + email);
        }
        this.email = email;
    }
}
