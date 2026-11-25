package com.projet.voxcare.controller;

import com.projet.voxcare.model.Soumission;
import com.projet.voxcare.service.SoumissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pro/soumissions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class ProSoumissionController {

    private final SoumissionService soumissionService;

    // Le professionnel soumet une information
    @PostMapping
    public ResponseEntity<Soumission> creerSoumission(
            @RequestBody Soumission soumission,
            @RequestParam Long professionnelId) {
        return ResponseEntity.ok(soumissionService.creerSoumission(soumission, professionnelId));
    }
}