package com.projet.voxcare.service;

import com.projet.voxcare.model.Diffusion;
import com.projet.voxcare.repository.AvisRepository;
import com.projet.voxcare.repository.DiffusionRepository;
import com.projet.voxcare.repository.RapportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RapportService {

    private final DiffusionRepository diffusionRepository;
    private final AvisRepository avisRepository;
    private final RapportRepository rapportRepository;

    public Map<String, Object> genererStatistiquesStructure(Long structureId) {
        // Logique simplifiée pour le MVP
        Map<String, Object> stats = new HashMap<>();
        
        // Note : Pour une vraie implémentation, il faudrait filtrer les diffusions par les articles de la structure
        List<Diffusion> diffusions = diffusionRepository.findAll();
        int totalEcoutes = diffusions.stream().mapToInt(Diffusion::getNombreEcoutes).sum();
        int totalAppels = diffusions.stream().mapToInt(Diffusion::getNombreAppels).sum();

        stats.put("totalEcoutes", totalEcoutes);
        stats.put("totalAppels", totalAppels);
        
        return stats;
    }
}