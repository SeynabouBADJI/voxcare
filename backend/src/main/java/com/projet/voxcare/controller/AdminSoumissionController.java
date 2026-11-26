package com.projet.voxcare.controller;

import com.projet.voxcare.model.Soumission;
import com.projet.voxcare.model.StatutSoumission;
import com.projet.voxcare.service.ArticleService;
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
    private final ArticleService articleService; 


    @GetMapping
    public ResponseEntity<List<Soumission>> getAllSoumissions() {
        return ResponseEntity.ok(soumissionService.getAllSoumissions());
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Soumission>> getSoumissionsByStatut(@PathVariable StatutSoumission statut) {
        return ResponseEntity.ok(soumissionService.getSoumissionsByStatut(statut));
    }

    // Route générique pour changer de statut manuellement
    @PutMapping("/{id}/statut")
    public ResponseEntity<Soumission> changerStatut(
            @PathVariable Long id,
            @RequestParam StatutSoumission nouveauStatut) {
        return ResponseEntity.ok(soumissionService.changerStatut(id, nouveauStatut));
    }

    // ✅ Route spécifique appelée par le bouton "Valider" d'Angular
    @PutMapping("/{id}/valider")
    public ResponseEntity<Soumission> validerSoumission(@PathVariable Long id) {
        return ResponseEntity.ok(soumissionService.changerStatut(id, StatutSoumission.EN_TRADUCTION));
    }

     @PutMapping("/{id}/publier")
    public ResponseEntity<?> publierDepuisSoumission(@PathVariable Long id) {
        // 1. On récupère la soumission
        Soumission soumission = soumissionService.getSoumissionById(id); // Il faut créer cette méthode si elle n'existe pas
        
        // 2. On vérifie qu'un article est bien lié
        if (soumission.getArticle() == null) {
            return ResponseEntity.badRequest().body("Aucun article n'est lié à cette soumission.");
        }

        // 3. On publie l'article via son ID
        articleService.publierArticle(soumission.getArticle().getId());
        
        // 4. On met à jour le statut de la soumission
        soumissionService.changerStatut(id, StatutSoumission.DIFFUSEE);

        return ResponseEntity.ok("Article publié avec succès !");
    }

        // ✅ Route pour mettre à la une (ou retirer)
    @PutMapping("/{id}/a-la-une")
    public ResponseEntity<?> toggleALaUneDepuisSoumission(@PathVariable Long id) {
        Soumission soumission = soumissionService.getSoumissionById(id);
        
        if (soumission.getArticle() == null) {
            return ResponseEntity.badRequest().body(java.util.Map.of("message", "Aucun article n'est lié à cette soumission."));
        }

        // On appelle le service d'article pour basculer le statut "à la une"
        articleService.toggleALaUne(soumission.getArticle().getId());

        return ResponseEntity.ok(java.util.Map.of("message", "Statut 'À la une' mis à jour !"));
    }
}