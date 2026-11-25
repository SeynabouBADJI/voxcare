package com.projet.voxcare.repository;

import com.projet.voxcare.model.Domaine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DomaineRepository extends JpaRepository<Domaine, Long> {
    // Pour récupérer uniquement les domaines principaux (ceux qui n'ont pas de parent)
    List<Domaine> findByParentIsNull();
    
    // Pour récupérer les sous-domaines d'un domaine parent
    List<Domaine> findByParentId(Long parentId);
}