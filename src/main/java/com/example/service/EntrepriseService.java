package com.example.service;

import com.example.model.Entreprise;
import com.example.model.Espace; // Import Espace model
import com.example.model.TypeEntreprise;
import com.example.repository.EntrepriseRepository;
import com.example.repository.EspaceRepository; // Import EspaceRepository
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList; // Import ArrayList for initializing list

@Service
public class EntrepriseService {

    @Autowired
    private EntrepriseRepository entrepriseRepository;

    @Autowired
    private EspaceRepository espaceRepository; // Autowire EspaceRepository

    public List<Entreprise> getAllEntreprises() {
        return entrepriseRepository.findAll();
    }

    public Entreprise getEntrepriseById(Long id) {
        return entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise not found"));
    }

    public Entreprise createEntreprise(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    public Entreprise updateEntreprise(Long id, Entreprise entrepriseDetails) {
        Entreprise entreprise = getEntrepriseById(id);
        entreprise.setNom(entrepriseDetails.getNom());
        entreprise.setResponsable_nom(entrepriseDetails.getResponsable_nom());
        entreprise.setResponsable_email(entrepriseDetails.getResponsable_email());
        entreprise.setResponsable_tel(entrepriseDetails.getResponsable_tel());
        entreprise.setTypeEntreprise(entrepriseDetails.getTypeEntreprise());
        return entrepriseRepository.save(entreprise);
    }

    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    public List<Entreprise> getEntreprisesByType(Long typeEntrepriseId) {
        TypeEntreprise typeEntreprise = new TypeEntreprise();
        typeEntreprise.setId(typeEntrepriseId);
        return entrepriseRepository.findByTypeEntreprise(typeEntreprise);
    }

    // New method to add an Espace to an Entreprise
    public Espace addEspaceToEntreprise(Long entrepriseId, Espace espace) {
        Entreprise entreprise = getEntrepriseById(entrepriseId);
        espace.setEntreprise(entreprise); // Assuming Espace has a setEntreprise method

        Espace savedEspace = espaceRepository.save(espace);

        if (entreprise.getEspaces() == null) {
            entreprise.setEspaces(new ArrayList<>());
        }
        entreprise.getEspaces().add(savedEspace);
        entrepriseRepository.save(entreprise); // Save the updated entreprise

        return savedEspace;
    }
}
