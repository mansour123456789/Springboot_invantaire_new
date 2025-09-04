package com.example.controller;

import com.example.model.TypeEntreprise;
import com.example.service.TypeEntrepriseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/type-entreprises", "/api/types"})
public class TypeEntrepriseController {

    @Autowired
    private TypeEntrepriseService typeEntrepriseService;

    @GetMapping
    public List<TypeEntreprise> getAllTypeEntreprises() {
        return typeEntrepriseService.getAllTypeEntreprises();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TypeEntreprise> getTypeEntrepriseById(@PathVariable Long id) {
        TypeEntreprise typeEntreprise = typeEntrepriseService.getTypeEntrepriseById(id);
        return ResponseEntity.ok(typeEntreprise);
    }

    @PostMapping
    public ResponseEntity<TypeEntreprise> createTypeEntreprise(@RequestBody TypeEntreprise typeEntreprise) {
        TypeEntreprise createdTypeEntreprise = typeEntrepriseService.createTypeEntreprise(typeEntreprise);
        return new ResponseEntity<>(createdTypeEntreprise, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TypeEntreprise> updateTypeEntreprise(@PathVariable Long id, @RequestBody TypeEntreprise typeEntrepriseDetails) {
        TypeEntreprise updatedTypeEntreprise = typeEntrepriseService.updateTypeEntreprise(id, typeEntrepriseDetails);
        return ResponseEntity.ok(updatedTypeEntreprise);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTypeEntreprise(@PathVariable Long id) {
        typeEntrepriseService.deleteTypeEntreprise(id);
        return ResponseEntity.noContent().build();
    }
}
