package com.projet.voxcare.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.projet.voxcare.model.Avis;
import com.projet.voxcare.model.StatutAvis;
import com.projet.voxcare.service.AvisService;

import lombok.RequiredArgsConstructor; // 👈 Import Lombok

@RestController
@RequestMapping("/api/admin/avis")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor // 👈 Génère le constructeur pour l'injection
public class AdminAvisController {

    // 👇 Injection du service
    private final AvisService avisService;

    // Voir tous les avis en attente
    @GetMapping("/en-attente")
    public ResponseEntity<List<Avis>> getAvisEnAttente() {
        return ResponseEntity.ok(avisService.getAvisEnAttente());
    }

    @PutMapping("/{id}/approuver")
    public ResponseEntity<?> approuver(@PathVariable Long id) {
        avisService.approuverAvis(id);
        return ResponseEntity.ok("Avis approuvé");
    }

    // Rejeter (supprimer) un avis
    @DeleteMapping("/{id}")
    public ResponseEntity<?> rejeter(@PathVariable Long id) {
        avisService.supprimerAvis(id);
        return ResponseEntity.ok("Avis supprimé");
    }
}