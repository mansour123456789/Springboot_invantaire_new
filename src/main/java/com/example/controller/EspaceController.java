package com.example.controller;

import com.example.model.Espace;
import com.example.service.EspaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/espaces")
public class EspaceController {

    @Autowired
    private EspaceService espaceService;

    @GetMapping
    public List<Espace> getAllEspaces() {
        return espaceService.getAllEspaces();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Espace> getEspaceById(@PathVariable Long id) {
        Espace espace = espaceService.getEspaceById(id);
        return ResponseEntity.ok(espace);
    }

    @PostMapping
    public ResponseEntity<Espace> createEspace(@RequestBody Espace espace) {
        Espace createdEspace = espaceService.createEspace(espace);
        return new ResponseEntity<>(createdEspace, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Espace> updateEspace(@PathVariable Long id, @RequestBody Espace espaceDetails) {
        Espace updatedEspace = espaceService.updateEspace(id, espaceDetails);
        return ResponseEntity.ok(updatedEspace);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEspace(@PathVariable Long id) {
        espaceService.deleteEspace(id);
        return ResponseEntity.noContent().build();
    }
}
