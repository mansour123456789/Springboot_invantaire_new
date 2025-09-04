package com.example.service;

import com.example.model.TypeEntreprise;
import com.example.repository.TypeEntrepriseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeEntrepriseService {

    @Autowired
    private TypeEntrepriseRepository typeEntrepriseRepository;

    public List<TypeEntreprise> getAllTypeEntreprises() {
        return typeEntrepriseRepository.findAll();
    }

    public TypeEntreprise getTypeEntrepriseById(Long id) {
        return typeEntrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TypeEntreprise not found"));
    }

    public TypeEntreprise createTypeEntreprise(TypeEntreprise typeEntreprise) {
        return typeEntrepriseRepository.save(typeEntreprise);
    }

    public TypeEntreprise updateTypeEntreprise(Long id, TypeEntreprise typeEntrepriseDetails) {
        TypeEntreprise typeEntreprise = getTypeEntrepriseById(id);
        typeEntreprise.setLibelle(typeEntrepriseDetails.getLibelle());
        return typeEntrepriseRepository.save(typeEntreprise);
    }

    public void deleteTypeEntreprise(Long id) {
        typeEntrepriseRepository.deleteById(id);
    }
}
