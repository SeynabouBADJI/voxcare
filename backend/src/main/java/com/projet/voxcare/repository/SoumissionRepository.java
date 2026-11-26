package com.projet.voxcare.repository;

import com.projet.voxcare.model.StatutSoumission;
import com.projet.voxcare.model.Soumission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SoumissionRepository extends JpaRepository<Soumission, Long> {
    List<Soumission> findByStatut(StatutSoumission statut);
    List<Soumission> findByProfessionnelId(Long professionnelId);
    List<Soumission> findByProfessionnelStructureId(Long structureId);
    
}