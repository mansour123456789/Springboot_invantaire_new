package com.example.service;

import com.example.model.Employe;
import com.example.model.Produit;
import com.example.repository.EmployeRepository;
import com.example.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {

    @Autowired
    private EmployeRepository employeRepository;

    @Autowired
    private ProduitRepository produitRepository;

    public List<Employe> getAllEmployes() {
        return employeRepository.findAll();
    }

    public Employe getEmployeById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employe not found"));
    }

    public Employe createEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    public Employe updateEmploye(Long id, Employe employeDetails) {
        Employe employe = getEmployeById(id);
        employe.setNom(employeDetails.getNom());
        employe.setPrenom(employeDetails.getPrenom());
        employe.setEmail(employeDetails.getEmail());
        employe.setTelephone(employeDetails.getTelephone());
        employe.setPoste(employeDetails.getPoste());
        employe.setEntreprise(employeDetails.getEntreprise());
        return employeRepository.save(employe);
    }

    public void deleteEmploye(Long id) {
        employeRepository.deleteById(id);
    }

    public Produit assignProductToEmploye(Long employeId, Long productId) {
        Employe employe = getEmployeById(employeId);
        Produit produit = produitRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        produit.setEmploye(employe);
        produit.setEspace(null); // A product can only be assigned to an employee OR an espace
        return produitRepository.save(produit);
    }

    public List<Produit> getProductsByEmploye(Long employeId) {
        Employe employe = getEmployeById(employeId);
        return produitRepository.findByEmploye(employe);
    }
}
