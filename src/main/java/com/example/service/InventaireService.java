package com.example.service;

import com.example.dto.InventaireDto;
import com.example.dto.LancerInventaireRequest;
import com.example.dto.LancerInventaireResponse;
import com.example.model.*;
import com.example.repository.*;
import com.example.model.StatutInventaireProduit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class InventaireService {

    @Autowired
    private InventaireRepository inventaireRepository;

    @Autowired
    private EspaceRepository espaceRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private Inventaire_ProduitRepository inventaireProduitRepository;

    public LancerInventaireResponse lancerInventaire(LancerInventaireRequest request) {
        Espace espace = espaceRepository.findById(request.getEspaceId())
                .orElseThrow(() -> new RuntimeException("Espace not found"));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Inventaire inventaire = new Inventaire();
        inventaire.setEspace(espace);
        inventaire.setUser(user);
        inventaire.setDate_inventaire(new Date());
        inventaire = inventaireRepository.save(inventaire);

        Set<String> rfidTagsScannes = new HashSet<>(request.getRfidTags());
        List<Produit> produitsAttendus = produitRepository.findByEspace(espace);
        Set<String> rfidTagsAttendus = produitsAttendus.stream().map(Produit::getRfid_tag).collect(Collectors.toSet());

        Set<String> detected = new HashSet<>(rfidTagsScannes);
        detected.retainAll(rfidTagsAttendus);

        Set<String> manquant = new HashSet<>(rfidTagsAttendus);
        manquant.removeAll(rfidTagsScannes);

        Set<String> surplus = new HashSet<>(rfidTagsScannes);
        surplus.removeAll(rfidTagsAttendus);

        for (String tag : detected) {
            Produit produit = produitRepository.findByRfid_tag(tag).orElseThrow(() -> new RuntimeException("Produit not found"));
            Inventaire_Produit inventaireProduit = new Inventaire_Produit();
            inventaireProduit.setInventaire(inventaire);
            inventaireProduit.setProduit(produit);
            inventaireProduit.setStatut(StatutInventaireProduit.VALIDE);
            inventaireProduitRepository.save(inventaireProduit);
        }

        for (String tag : manquant) {
            Produit produit = produitRepository.findByRfid_tag(tag).orElseThrow(() -> new RuntimeException("Produit not found"));
            Inventaire_Produit inventaireProduit = new Inventaire_Produit();
            inventaireProduit.setInventaire(inventaire);
            inventaireProduit.setProduit(produit);
            inventaireProduit.setStatut(StatutInventaireProduit.MANQUANT);
            inventaireProduitRepository.save(inventaireProduit);
        }

        for (String tag : surplus) {
            // For surplus products, we might not have them in our DB
            // Or they might be in the wrong location
            Produit produit = produitRepository.findByRfid_tag(tag).orElse(null);
            Inventaire_Produit inventaireProduit = new Inventaire_Produit();
            inventaireProduit.setInventaire(inventaire);
            inventaireProduit.setProduit(produit); // Can be null
            inventaireProduit.setRfid_tag_detecte(tag); // Store the RFID tag for unknown/surplus products
            inventaireProduit.setStatut(StatutInventaireProduit.SURPLUS);
            inventaireProduitRepository.save(inventaireProduit);
        }

        return new LancerInventaireResponse(detected, manquant, surplus);
    }

    public List<Inventaire_Produit> getInventaireProduitsByInventaireIdAndStatut(Long inventaireId, StatutInventaireProduit statut) {
        Inventaire inventaire = inventaireRepository.findById(inventaireId)
                .orElseThrow(() -> new RuntimeException("Inventaire not found"));
        return inventaireProduitRepository.findByInventaireAndStatut(inventaire, statut);
    }

    public List<InventaireDto> getAllInventaires() {
        return inventaireRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public InventaireDto getInventaireById(Long id) {
        Inventaire inventaire = inventaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventaire not found with id: " + id));
        return convertToDto(inventaire);
    }

    private InventaireDto convertToDto(Inventaire inventaire) {
        return new InventaireDto(
                inventaire.getId(),
                new java.sql.Date(inventaire.getDate_inventaire().getTime()),
                inventaire.getEspace().getNom(),
                inventaire.getInventaireProduits().size(),
                null, // Description can be added later
                0, // Validation logic can be added later
                List.of(inventaire.getEspace().getId()),
                List.of(inventaire.getUser().getId()),
                List.of(inventaire.getUser().getUsername()),
                List.of(inventaire.getEspace().getNom())
        );
    }
}
