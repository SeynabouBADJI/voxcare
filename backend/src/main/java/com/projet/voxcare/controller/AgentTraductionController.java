package com.projet.voxcare.controller;

import com.projet.voxcare.model.Traduction;
import com.projet.voxcare.service.FileStorageService;
import com.projet.voxcare.service.TraductionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/agent/traductions")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AgentTraductionController {

    private final TraductionService traductionService;
    private final FileStorageService fileStorageService;

    // Ajouter une traduction avec un fichier audio
    @PostMapping
    public ResponseEntity<Traduction> ajouterTraduction(
            @RequestParam Long articleId,
            @RequestParam Long langueId,
            @RequestParam Long agentId,
            @RequestParam String titreTraduit,
            @RequestParam String contenuTraduit,
            @RequestParam(value = "audio", required = false) MultipartFile audioFile) {

        Traduction traduction = new Traduction();
        traduction.setTitreTraduit(titreTraduit);
        traduction.setContenuTraduit(contenuTraduit);

        if (audioFile != null && !audioFile.isEmpty()) {
            String audioUrl = fileStorageService.uploadAudio(audioFile);
            traduction.setAudioUrl(audioUrl);
        }

        return ResponseEntity.ok(traductionService.ajouterTraduction(traduction, articleId, langueId, agentId));
    }

    // Valider une traduction
    @PutMapping("/{id}/valider")
    public ResponseEntity<Traduction> validerTraduction(@PathVariable Long id) {
        return ResponseEntity.ok(traductionService.validerTraduction(id));
    }
}