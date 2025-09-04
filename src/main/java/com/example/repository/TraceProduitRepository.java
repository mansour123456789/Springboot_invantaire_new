package com.example.repository;

import com.example.model.TraceProduit;
import com.example.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TraceProduitRepository extends JpaRepository<TraceProduit, Long> {
    List<TraceProduit> findByProduit(Produit produit);
}
