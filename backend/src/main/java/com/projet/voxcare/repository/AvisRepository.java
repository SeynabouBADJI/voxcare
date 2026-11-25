package com.projet.voxcare.repository;

import com.projet.voxcare.model.Avis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface AvisRepository extends JpaRepository<Avis, Long> {
    
    List<Avis> findByArticleId(Long articleId);
    
    List<Avis> findByEstModereFalse(); // Pour la modération
    
    // Anti-spam : vérifier si une IP a déjà voté pour cet article
    boolean existsByArticleIdAndIpHash(Long articleId, String ipHash);
    
    // Statistiques : moyenne des notes pour un article
    @Query("SELECT AVG(a.noteAccessibilite) FROM Avis a WHERE a.article.id = :articleId")
    Double getMoyenneAccessibilite(@Param("articleId") Long articleId);
    
    @Query("SELECT AVG(a.noteUtilite) FROM Avis a WHERE a.article.id = :articleId")
    Double getMoyenneUtilite(@Param("articleId") Long articleId);
}