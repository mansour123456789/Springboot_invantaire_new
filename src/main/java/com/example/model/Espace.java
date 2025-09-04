package com.example.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Espace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String responsable_nom;
    private String responsable_email;
    private String responsable_tel;

    @ManyToOne
    @JoinColumn(name = "entreprise_id")
    private Entreprise entreprise;

    @OneToMany(mappedBy = "espace")
    private List<Produit> produits;

    @OneToMany(mappedBy = "espace")
    private List<Inventaire> inventaires;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getResponsable_nom() {
        return responsable_nom;
    }

    public void setResponsable_nom(String responsable_nom) {
        this.responsable_nom = responsable_nom;
    }

    public String getResponsable_email() {
        return responsable_email;
    }

    public void setResponsable_email(String responsable_email) {
        this.responsable_email = responsable_email;
    }

    public String getResponsable_tel() {
        return responsable_tel;
    }

    public void setResponsable_tel(String responsable_tel) {
        this.responsable_tel = responsable_tel;
    }

    public Entreprise getEntreprise() {
        return entreprise;
    }

    public void setEntreprise(Entreprise entreprise) {
        this.entreprise = entreprise;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }

    public List<Inventaire> getInventaires() {
        return inventaires;
    }

    public void setInventaires(List<Inventaire> inventaires) {
        this.inventaires = inventaires;
    }
}
