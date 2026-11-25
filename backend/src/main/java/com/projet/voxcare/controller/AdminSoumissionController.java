package com.projet.voxcare.controller;

import com.projet.voxcare.model.Soumission;
import com.projet.voxcare.model.StatutSoumission;
import com.projet.voxcare.service.SoumissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/soumissions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AdminSoumissionController {

    private final SoumissionService soumissionService;

    @GetMapping
    public ResponseEntity<List<Soumission>> getAllSoumissions() {
        return ResponseEntity.ok(soumissionService.getAllSoumissions());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Soumission>> getSoumissionsByStatut(@PathVariable StatutSoumission statut) {
        return ResponseEntity.ok(soumissionService.getSoumissionsByStatut(statut));
    }

    // Changer le statut (ex: passer de RECUE à EN_VALIDATION)
    @PutMapping("/{id}/statut")
    public ResponseEntity<Soumission> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutSoumission nouveauStatut) {
        return ResponseEntity.ok(soumissionService.changerStatut(id, nouveauStatut));
    }
}