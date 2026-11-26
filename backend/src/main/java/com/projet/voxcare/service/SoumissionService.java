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

    public Soumission creerSoumission(Soumission soumission, Long professionnelId) {
        if (professionnelId != null) {
            User professionnel = userRepository.findById(professionnelId)
                    .orElseThrow(() -> new ResourceNotFoundException("Professionnel introuvable"));
            soumission.setProfessionnel(professionnel);
        }
        soumission.setDateSoumission(LocalDateTime.now());
        soumission.setStatut(StatutSoumission.RECUE);
        return soumissionRepository.save(soumission);
    }

    public List<Soumission> getAllSoumissions() {
        return soumissionRepository.findAll();
    }

    // ✅ Vérifie que cette méthode existe bien
    public List<Soumission> getSoumissionsByStatut(StatutSoumission statut) {
        return soumissionRepository.findByStatut(statut);
    }

    public Soumission changerStatut(Long soumissionId, StatutSoumission nouveauStatut) {
        Soumission soumission = soumissionRepository.findById(soumissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Soumission introuvable"));

        if (soumission.getStatut() == StatutSoumission.DIFFUSEE) {
            throw new BadRequestException("Une soumission déjà diffusée ne peut plus changer de statut.");
        }

        if (nouveauStatut == StatutSoumission.EN_TRADUCTION && soumission.getStatut() == StatutSoumission.RECUE) {
            Article nouvelArticle = new Article();
            nouvelArticle.setTitre(soumission.getTitre());
            nouvelArticle.setResume(soumission.getResume());
            nouvelArticle.setContenu(soumission.getInformationDetaillee());
            nouvelArticle.setDomaine(soumission.getDomaine());
            nouvelArticle.setDateCreation(LocalDateTime.now());
            nouvelArticle.setEstPublie(false); 
            nouvelArticle.setEstALaUne(false);
            nouvelArticle.setSoumission(soumission);
            
            articleRepository.save(nouvelArticle);
        }

        soumission.setStatut(nouveauStatut);
        return soumissionRepository.save(soumission);
    }

    public Soumission getSoumissionById(Long id) {
        return soumissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Soumission introuvable avec l'ID : " + id));
    }
}