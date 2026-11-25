package com.projet.voxcare.repository;

import com.projet.voxcare.model.Traduction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TraductionRepository extends JpaRepository<Traduction, Long> {
    
    // Trouver la traduction d'un article dans une langue spécifique
    Optional<Traduction> findByArticleIdAndLangueId(Long articleId, Long langueId);
    
    // Lister toutes les traductions d'un article
    List<Traduction> findByArticleId(Long articleId);
    
    // Pour l'agent : trouver les traductions non validées (à faire)
    List<Traduction> findByEstValideeFalse();
    
    // Pour l'agent : ses propres traductions
    List<Traduction> findByAgentId(Long agentId);
}