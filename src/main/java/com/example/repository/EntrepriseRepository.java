package com.example.repository;

import com.example.model.Entreprise;
import com.example.model.TypeEntreprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {
    List<Entreprise> findByTypeEntreprise(TypeEntreprise typeEntreprise);
}
