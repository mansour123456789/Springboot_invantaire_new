package com.example.service;

import com.example.model.Produit;
import com.example.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProduitService {

    @Autowired
    private ProduitRepository produitRepository;

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
    }

    public Produit createProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public Produit updateProduit(Long id, Produit produitDetails) {
        Produit produit = getProduitById(id);
        produit.setNom(produitDetails.getNom());
        produit.setReference(produitDetails.getReference());
        produit.setRfid_tag(produitDetails.getRfid_tag());
        produit.setCategorie(produitDetails.getCategorie());
        produit.setEtat(produitDetails.getEtat());
        produit.setDate_achat(produitDetails.getDate_achat());
        produit.setDate_fin_vie(produitDetails.getDate_fin_vie());
        produit.setEntreprise(produitDetails.getEntreprise());
        produit.setEmploye(produitDetails.getEmploye());
        produit.setEspace(produitDetails.getEspace());
        return produitRepository.save(produit);
    }

    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    public Produit updateProduitStatus(Long id, String newStatus) {
        Produit produit = getProduitById(id);
        produit.setEtat(newStatus);
        return produitRepository.save(produit);
    }
}
