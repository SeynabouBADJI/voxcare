package com.projet.voxcare.service;

import com.projet.voxcare.exception.BadRequestException;
import com.projet.voxcare.model.Avis;
import com.projet.voxcare.repository.ArticleRepository;
import com.projet.voxcare.repository.AvisRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisService {

    private final AvisRepository avisRepository;
    private final ArticleRepository articleRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Avis soumettreAvis(Avis avis, Long articleId, String ipAddress) {
        // Anti-spam : hachage de l'IP
        String ipHash = passwordEncoder.encode(ipAddress);

        if (avisRepository.existsByArticleIdAndIpHash(articleId, ipHash)) {
            throw new BadRequestException("Vous avez déjà donné votre avis sur cet article.");
        }

        avis.setArticle(articleRepository.findById(articleId)
                .orElseThrow(() -> new BadRequestException("Article introuvable.")));
        avis.setIpHash(ipHash);
        avis.setDateAvis(LocalDateTime.now());
        avis.setEstModere(false);

        return avisRepository.save(avis);
    }

    public List<Avis> getAvisByArticle(Long articleId) {
        return avisRepository.findByArticleId(articleId);
    }

    public Avis modererAvis(Long avisId) {
        Avis avis = avisRepository.findById(avisId)
                .orElseThrow(() -> new BadRequestException("Avis introuvable."));
        avis.setEstModere(true);
        return avisRepository.save(avis);
    }
}