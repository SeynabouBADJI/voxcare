package com.projet.voxcare.repository;

import com.projet.voxcare.model.Structure;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StructureRepository extends JpaRepository<Structure, Long> {
    Optional<Structure> findByNinea(String ninea);
}