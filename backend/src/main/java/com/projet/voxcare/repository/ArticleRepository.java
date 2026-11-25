package com.projet.voxcare.repository;

import com.projet.voxcare.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    
    // Articles publiés (pour le public)
    List<Article> findByEstPublieTrue();
    
    // Filtres pour la page publique
    List<Article> findByEstPublieTrueAndDomaineId(Long domaineId);
    
    // Recherche par mot-clé dans le titre
    List<Article> findByEstPublieTrueAndTitreContainingIgnoreCase(String keyword);
    
    // Recherche avancée (Domaine + Langue)
    @Query("SELECT DISTINCT a FROM Article a JOIN a.traductions t " +
           "WHERE a.estPublie = true AND a.domaine.id = :domaineId AND t.langue.id = :langueId")
    List<Article> findByDomaineAndLangue(@Param("domaineId") Long domaineId, @Param("langueId") Long langueId);

    List<Article> findByEstPublieFalse();

    List<Article> findByEstPublieTrueAndEstALaUneTrue();
}