package com.example.service;

import com.example.model.Produit;
import com.example.model.TraceProduit;
import com.example.repository.ProduitRepository;
import com.example.repository.TraceProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TraceProduitService {

    @Autowired
    private TraceProduitRepository traceProduitRepository;

    @Autowired
    private ProduitRepository produitRepository;

    public List<TraceProduit> getAllTraceProduits() {
        return traceProduitRepository.findAll();
    }

    public TraceProduit getTraceProduitById(Long id) {
        return traceProduitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TraceProduit not found"));
    }

    public TraceProduit createTraceProduit(TraceProduit traceProduit) {
        return traceProduitRepository.save(traceProduit);
    }

    public List<TraceProduit> getTraceProduitsByProduitId(Long produitId) {
        Produit produit = produitRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        return traceProduitRepository.findByProduit(produit);
    }

    public List<TraceProduit> getTraceProduitsByRfidTag(String rfidTag) {
        Produit produit = produitRepository.findByRfid_tag(rfidTag)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        return traceProduitRepository.findByProduit(produit);
    }
}
