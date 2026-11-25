package com.projet.voxcare.service;

import com.projet.voxcare.exception.BadRequestException;
import com.projet.voxcare.exception.ResourceNotFoundException;
import com.projet.voxcare.model.Article;
import com.projet.voxcare.model.Soumission;
import com.projet.voxcare.model.StatutSoumission;
import com.projet.voxcare.model.User;
import com.projet.voxcare.repository.ArticleRepository;
import com.projet.voxcare.repository.SoumissionRepository;
import com.projet.voxcare.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SoumissionService {

    private final SoumissionRepository soumissionRepository;
    private final UserRepository userRepository;
    private final ArticleRepository articleRepository;

    /**
     * Créer une nouvelle soumission (Formulaire Pro)
     */
    public Soumission creerSoumission(Soumission soumission, Long professionnelId) {
        // On vérifie si l'utilisateur existe
        if (professionnelId != null) {
            User professionnel = userRepository.findById(professionnelId)
                    .orElseThrow(() -> new ResourceNotFoundException("Professionnel introuvable avec l'ID : " + professionnelId));
            soumission.setProfessionnel(professionnel);
        }

        soumission.setDateSoumission(LocalDateTime.now());
        soumission.setStatut(StatutSoumission.RECUE);

        return soumissionRepository.save(soumission);
    }

    /**
     * Récupérer toutes les soumissions
     */
    public List<Soumission> getAllSoumissions() {
        return soumissionRepository.findAll();
    }

    /**
     * Récupérer les soumissions par statut
     */
    public List<Soumission> getSoumissionsByStatut(StatutSoumission statut) {
        return soumissionRepository.findByStatut(statut);
    }

    /**
     * Changer le statut d'une soumission et créer l'article si nécessaire
     */
    public Soumission changerStatut(Long soumissionId, StatutSoumission nouveauStatut) {
        Soumission soumission = soumissionRepository.findById(soumissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Soumission introuvable avec l'ID : " + soumissionId));

        // Empêcher de modifier une soumission déjà diffusée
        if (soumission.getStatut() == StatutSoumission.DIFFUSEE) {
            throw new BadRequestException("Une soumission déjà diffusée ne peut plus changer de statut.");
        }

        // ✅ LOGIQUE MÉTIER : Quand on valide la soumission, on crée l'Article
        if (nouveauStatut == StatutSoumission.EN_TRADUCTION && soumission.getStatut() == StatutSoumission.RECUE) {
            
            Article nouvelArticle = new Article();
            // On met un titre par défaut (l'admin pourra le modifier plus tard)
            nouvelArticle.setTitre("À définir - Soumission #" + soumission.getId());
            nouvelArticle.setResume(soumission.getResume());
            nouvelArticle.setContenu(soumission.getInformationDetaillee());
            nouvelArticle.setDomaine(soumission.getDomaine());
            nouvelArticle.setDateCreation(LocalDateTime.now());
            nouvelArticle.setEstPublie(false); // Il reste en brouillon

            // On lie l'article à la soumission
            nouvelArticle.setSoumission(soumission);
            
            // On sauvegarde l'article
            articleRepository.save(nouvelArticle);
        }

        // On met à jour le statut de la soumission
        soumission.setStatut(nouveauStatut);
        return soumissionRepository.save(soumission);
    }
}