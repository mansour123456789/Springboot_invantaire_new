package com.example.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Entreprise {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String responsable_nom;
    private String responsable_email;
    private String responsable_tel;

    @ManyToOne
    @JoinColumn(name = "type_id")
    @JsonBackReference("typeEntreprise-entreprises")
    private TypeEntreprise typeEntreprise;

    @OneToMany(mappedBy = "entreprise")
    private List<User> users;

    @OneToMany(mappedBy = "entreprise")
    private List<Employe> employes;

    @OneToMany(mappedBy = "entreprise")
    private List<Espace> espaces;

    @OneToMany(mappedBy = "entreprise")
    private List<Produit> produits;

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

    public TypeEntreprise getTypeEntreprise() {
        return typeEntreprise;
    }

    public void setTypeEntreprise(TypeEntreprise typeEntreprise) {
        this.typeEntreprise = typeEntreprise;
    }

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public List<Employe> getEmployes() {
        return employes;
    }

    public void setEmployes(List<Employe> employes) {
        this.employes = employes;
    }

    public List<Espace> getEspaces() {
        return espaces;
    }

    public void setEspaces(List<Espace> espaces) {
        this.espaces = espaces;
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void setProduits(List<Produit> produits) {
        this.produits = produits;
    }
}
