package com.projet.voxcare.service;

import com.projet.voxcare.exception.ResourceNotFoundException;
import com.projet.voxcare.model.Article;
import com.projet.voxcare.model.Domaine;
import com.projet.voxcare.repository.ArticleRepository;
import com.projet.voxcare.repository.DomaineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final DomaineRepository domaineRepository;

    // --- Côté Admin ---

    public Article creerArticle(Article article) {
        if (article.getDomaine() != null && article.getDomaine().getId() != null) {
            Domaine domaine = domaineRepository.findById(article.getDomaine().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Domaine introuvable."));
            article.setDomaine(domaine);
        }
        article.setDateCreation(LocalDateTime.now());
        article.setEstPublie(false);
        return articleRepository.save(article);
    }

    public Article publierArticle(Long articleId) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new ResourceNotFoundException("Article introuvable."));
        article.setEstPublie(true);
        article.setDatePublication(LocalDateTime.now());
        return articleRepository.save(article);
    }

    public Article toggleALaUne(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article introuvable"));
        
        article.setEstALaUne(!article.isEstALaUne());
        return articleRepository.save(article);
    }

    public List<Article> getArticlesNonPublies() {
        return articleRepository.findByEstPublieFalse();
    }

    // --- Côté Public ---

    public List<Article> getArticlesPublies() {
        return articleRepository.findByEstPublieTrue();
    }

    public List<Article> getArticlesALaUne() {
        return articleRepository.findByEstPublieTrueAndEstALaUneTrue();
    }

    // ✅ MÉTHODE AJOUTÉE : Filtrer par domaine
    public List<Article> getArticlesByDomaine(Long domaineId) {
        return articleRepository.findByEstPublieTrueAndDomaineId(domaineId);
    }

    // ✅ MÉTHODE AJOUTÉE : Recherche par mot-clé dans le titre
    public List<Article> rechercherArticles(String keyword) {
        return articleRepository.findByEstPublieTrueAndTitreContainingIgnoreCase(keyword);
    }

    public Article getArticleById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article introuvable."));
        if (!article.isEstPublie()) {
            throw new ResourceNotFoundException("Cet article n'est pas encore publié.");
        }
        return article;
    }
}