package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.Inventaire;
import com.example.model.Inventaire_Produit;
import com.example.repository.InventaireRepository;
import com.example.repository.Inventaire_ProduitRepository;

@Service
public class ProduitInventaireService {

    @Autowired
    private Inventaire_ProduitRepository produitRepository;

    @Autowired
    private InventaireRepository inventaireRepository;

    public Inventaire_Produit createProduit(Inventaire_Produit produit, Long inventaireId) {
        Inventaire inventaire = inventaireRepository.findById(inventaireId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        produit.setInventaire(inventaire);
        return produitRepository.save(produit);
    }

    public List<Inventaire_Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Inventaire_Produit getProduitById(Long id) {
        return produitRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Inventaire_Produit updateProduit(Long id, Inventaire_Produit produitDetails) {
        Inventaire_Produit produit = getProduitById(id);
        // produit.setNomProduit(produitDetails.getNomProduit());
        // produit.setRfidTag(produitDetails.getRfidTag());
        return produitRepository.save(produit);
    }

    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }
}