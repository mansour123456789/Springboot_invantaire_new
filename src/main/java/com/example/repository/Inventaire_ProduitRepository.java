package com.example.repository;

import com.example.model.Inventaire_Produit;
import com.example.model.Inventaire;
import com.example.model.StatutInventaireProduit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Inventaire_ProduitRepository extends JpaRepository<Inventaire_Produit, Long> {
    List<Inventaire_Produit> findByInventaire(Inventaire inventaire);
    List<Inventaire_Produit> findByInventaireAndStatut(Inventaire inventaire, StatutInventaireProduit statut);
}
