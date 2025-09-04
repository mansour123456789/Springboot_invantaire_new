package com.example.repository;

import com.example.model.Employe;
import com.example.model.Espace;
import com.example.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByEspace(Espace espace);
    List<Produit> findByEmploye(Employe employe);

    @Query("SELECT p FROM Produit p WHERE p.rfid_tag = :rfid_tag")
    Optional<Produit> findByRfid_tag(@Param("rfid_tag") String rfid_tag);
}
