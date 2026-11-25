package com.projet.voxcare.controller;

import com.projet.voxcare.model.Article;
import com.projet.voxcare.service.ArticleService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/articles")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class AdminArticleController {

    private final ArticleService articleService;

    @PostMapping
    public ResponseEntity<Article> creerArticle(@RequestBody Article article) {
        return ResponseEntity.ok(articleService.creerArticle(article));
    }

    @GetMapping("/brouillons")
    public ResponseEntity<List<Article>> getArticlesBrouillon() {
        // On récupère les articles non publiés
        return ResponseEntity.ok(articleService.getArticlesNonPublies());
    }

    @PutMapping("/{id}/publier")
    public ResponseEntity<Article> publierArticle(@PathVariable Long id) {
        return ResponseEntity.ok(articleService.publierArticle(id));
    }

    @PutMapping("/{id}/a-la-une")
    public ResponseEntity<Article> toggleALaUne(@PathVariable Long id) {
        return ResponseEntity.ok(articleService.toggleALaUne(id));
    }
}