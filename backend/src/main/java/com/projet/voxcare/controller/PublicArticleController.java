package com.projet.voxcare.controller;

import com.projet.voxcare.dto.AvisRequestDTO;
import com.projet.voxcare.model.Avis;
import com.projet.voxcare.model.Article;
import com.projet.voxcare.service.ArticleService;
import com.projet.voxcare.service.AvisService;
import com.projet.voxcare.service.AvisService.DejaVoteException;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/public/articles")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class PublicArticleController {

    private final ArticleService articleService;
    private final AvisService avisService;

    @GetMapping
    public ResponseEntity<List<Article>> getArticles(
            @RequestParam(required = false) Long domaineId,
            @RequestParam(required = false) String keyword) {
        
        if (domaineId != null) {
            return ResponseEntity.ok(articleService.getArticlesByDomaine(domaineId));
        }
        if (keyword != null) {
            return ResponseEntity.ok(articleService.rechercherArticles(keyword));
        }
        return ResponseEntity.ok(articleService.getArticlesPublies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Article> getArticleById(@PathVariable Long id) {
        return ResponseEntity.ok(articleService.getArticleById(id));
    }

    @GetMapping("/a-la-une")
    public ResponseEntity<List<Article>> getArticlesALaUne() {
        return ResponseEntity.ok(articleService.getArticlesALaUne());
    }

    @PostMapping("/{id}/avis")
    public ResponseEntity<Avis> soumettreAvis(
            @PathVariable Long id,
            @RequestBody AvisRequestDTO avisRequest,
            HttpServletRequest request) {
        
        String ipAddress = request.getRemoteAddr();
        
        Avis avis = new Avis();
        avis.setNoteAccessibilite(avisRequest.getNoteAccessibilite());
        avis.setNoteUtilite(avisRequest.getNoteUtilite());
        avis.setNoteImpactPositif(avisRequest.getNoteImpactPositif());
        avis.setNoteImpactNegatif(avisRequest.getNoteImpactNegatif());
        avis.setNoteImpressionGenerale(avisRequest.getNoteImpressionGenerale());
        avis.setNoteRecommandation(avisRequest.getNoteRecommandation());
        avis.setCommentaire(avisRequest.getCommentaire());

        return ResponseEntity.ok(avisService.soumettreAvis(avis, id, ipAddress));
    }

    @GetMapping("/{id}/avis")
    public ResponseEntity<List<Avis>> getAvisApprouves(@PathVariable Long id) {
        return ResponseEntity.ok(avisService.getAvisApprouves(id));
    }

    @ExceptionHandler(DejaVoteException.class)
public ResponseEntity<?> handleDejaVote(DejaVoteException ex) {
    return ResponseEntity.badRequest().body(Map.of("message", ex.getMessage()));
}
}