package com.example.controller;

import com.example.model.TraceProduit;
import com.example.service.TraceProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trace-produits")
public class TraceProduitController {

    @Autowired
    private TraceProduitService traceProduitService;

    @GetMapping
    public List<TraceProduit> getAllTraceProduits() {
        return traceProduitService.getAllTraceProduits();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TraceProduit> getTraceProduitById(@PathVariable Long id) {
        TraceProduit traceProduit = traceProduitService.getTraceProduitById(id);
        return ResponseEntity.ok(traceProduit);
    }

    @PostMapping
    public ResponseEntity<TraceProduit> createTraceProduit(@RequestBody TraceProduit traceProduit) {
        TraceProduit createdTraceProduit = traceProduitService.createTraceProduit(traceProduit);
        return new ResponseEntity<>(createdTraceProduit, HttpStatus.CREATED);
    }
}
