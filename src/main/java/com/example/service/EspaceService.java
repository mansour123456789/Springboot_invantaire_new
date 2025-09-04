package com.example.service;

import com.example.model.Espace;
import com.example.model.Produit;
import com.example.repository.EspaceRepository;
import com.example.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspaceService {

    @Autowired
    private EspaceRepository espaceRepository;

    @Autowired
    private ProduitRepository produitRepository;

    public List<Espace> getAllEspaces() {
        return espaceRepository.findAll();
    }

    public Espace getEspaceById(Long id) {
        return espaceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Espace not found"));
    }

    public Espace createEspace(Espace espace) {
        return espaceRepository.save(espace);
    }

    public Espace updateEspace(Long id, Espace espaceDetails) {
        Espace espace = getEspaceById(id);
        espace.setNom(espaceDetails.getNom());
        espace.setResponsable_nom(espaceDetails.getResponsable_nom());
        espace.setResponsable_email(espaceDetails.getResponsable_email());
        espace.setResponsable_tel(espaceDetails.getResponsable_tel());
        espace.setEntreprise(espaceDetails.getEntreprise());
        return espaceRepository.save(espace);
    }

    public void deleteEspace(Long id) {
        espaceRepository.deleteById(id);
    }

    public Produit assignProductToEspace(Long espaceId, Long productId) {
        Espace espace = getEspaceById(espaceId);
        Produit produit = produitRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        produit.setEspace(espace);
        produit.setEmploye(null); // A product can only be assigned to an employee OR an espace
        return produitRepository.save(produit);
    }

    public List<Produit> getProductsByEspace(Long espaceId) {
        Espace espace = getEspaceById(espaceId);
        return produitRepository.findByEspace(espace);
    }
}
