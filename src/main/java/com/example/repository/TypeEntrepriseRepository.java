package com.example.repository;

import com.example.model.TypeEntreprise;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypeEntrepriseRepository extends JpaRepository<TypeEntreprise, Long> {
}
