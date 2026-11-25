package com.projet.voxcare.repository;

import com.projet.voxcare.model.Langue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LangueRepository extends JpaRepository<Langue, Long> {
    Optional<Langue> findByCode(String code);
    List<Langue> findByEstActiveTrue();
}