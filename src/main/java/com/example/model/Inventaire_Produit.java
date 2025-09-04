package com.example.model;

import jakarta.persistence.*;

@Entity
public class Inventaire_Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "inventaire_id")
    private Inventaire inventaire;

    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = true)
    private Produit produit;

    private String rfid_tag_detecte;

    @Enumerated(EnumType.STRING)
    private StatutInventaireProduit statut;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

    public void setInventaire(Inventaire inventaire) {
        this.inventaire = inventaire;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    public String getRfid_tag_detecte() {
        return rfid_tag_detecte;
    }

    public void setRfid_tag_detecte(String rfid_tag_detecte) {
        this.rfid_tag_detecte = rfid_tag_detecte;
    }

    public StatutInventaireProduit getStatut() {
        return statut;
    }

    public void setStatut(StatutInventaireProduit statut) {
        this.statut = statut;
    }
}
