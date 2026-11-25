package com.projet.voxcare.repository;

import com.projet.voxcare.model.Rapport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RapportRepository extends JpaRepository<Rapport, Long> {
    List<Rapport> findByStructureId(Long structureId);
    Optional<Rapport> findByStructureIdAndMoisAndAnnee(Long structureId, int mois, int annee);
}