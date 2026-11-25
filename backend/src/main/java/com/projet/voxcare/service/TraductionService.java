package com.projet.voxcare.service;

import com.projet.voxcare.exception.ResourceNotFoundException;
import com.projet.voxcare.model.Langue;
import com.projet.voxcare.model.Traduction;
import com.projet.voxcare.repository.ArticleRepository;
import com.projet.voxcare.repository.LangueRepository;
import com.projet.voxcare.repository.TraductionRepository;
import com.projet.voxcare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TraductionService {

    private final TraductionRepository traductionRepository;
    private final ArticleRepository articleRepository;
    private final LangueRepository langueRepository;
    private final UserRepository userRepository;

    public Traduction ajouterTraduction(Traduction traduction, Long articleId, Long langueId, Long agentId) {
        traduction.setArticle(articleRepository.findById(articleId)
                .orElseThrow(() -> new ResourceNotFoundException("Article introuvable.")));
        traduction.setLangue(langueRepository.findById(langueId)
                .orElseThrow(() -> new ResourceNotFoundException("Langue introuvable.")));
        traduction.setAgent(userRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent introuvable.")));
        traduction.setEstValidee(false);

        return traductionRepository.save(traduction);
    }

    public Traduction validerTraduction(Long traductionId) {
        Traduction traduction = traductionRepository.findById(traductionId)
                .orElseThrow(() -> new ResourceNotFoundException("Traduction introuvable."));
        traduction.setEstValidee(true);
        return traductionRepository.save(traduction);
    }

    public List<Traduction> getTraductionsByArticle(Long articleId) {
        return traductionRepository.findByArticleId(articleId);
    }
}