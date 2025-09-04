package com.example.model;

import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
public class Inventaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Date date_inventaire;

    @ManyToOne
    @JoinColumn(name = "espace_id")
    private Espace espace;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "inventaire")
    private List<Inventaire_Produit> inventaireProduits;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDate_inventaire() {
        return date_inventaire;
    }

    public void setDate_inventaire(Date date_inventaire) {
        this.date_inventaire = date_inventaire;
    }

    public Espace getEspace() {
        return espace;
    }

    public void setEspace(Espace espace) {
        this.espace = espace;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Inventaire_Produit> getInventaireProduits() {
        return inventaireProduits;
    }

    public void setInventaireProduits(List<Inventaire_Produit> inventaireProduits) {
        this.inventaireProduits = inventaireProduits;
    }
}
