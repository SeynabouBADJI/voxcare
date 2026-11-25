package com.projet.voxcare.repository;

import com.projet.voxcare.model.CanalDiffusion;
import com.projet.voxcare.model.Diffusion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DiffusionRepository extends JpaRepository<Diffusion, Long> {
    List<Diffusion> findByArticleId(Long articleId);
    List<Diffusion> findByZoneId(Long zoneId);
    List<Diffusion> findByCanal(CanalDiffusion canal);
}