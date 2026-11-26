package com.projet.voxcare.service;

import com.projet.voxcare.model.Avis;
import com.projet.voxcare.model.Article;
import com.projet.voxcare.model.StatutAvis;
import com.projet.voxcare.repository.AvisRepository;
import com.projet.voxcare.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisService {

    private final AvisRepository avisRepository;
    private final ArticleRepository articleRepository;

    // --- Côté Public (Visiteur) ---

    public Avis soumettreAvis(Avis avis, Long articleId, String ipAddress) {
    String ipHachee = IpUtils.hasherIP(ipAddress);
    avis.setIpHash(ipHachee);

    boolean dejaVote = avisRepository.existsByIpHashAndArticleIdAndDateCreationAfter(
        ipHachee, articleId, LocalDateTime.now().minusDays(1)
    );

    if (dejaVote) {
    throw new DejaVoteException("Vous avez déjà donné votre avis sur cet article récemment.");
}

    Article article = articleRepository.findById(articleId)
            .orElseThrow(() -> new RuntimeException("Article introuvable"));
    avis.setArticle(article);
    
    // 👇 Par défaut, l'avis n'est pas modéré
    avis.setEstModere(false);

    return avisRepository.save(avis);
}

    public List<Avis> getAvisEnAttente() {
        return avisRepository.findByEstModereFalse();
    }

    public void approuverAvis(Long id) {
        Avis avis = avisRepository.findById(id).orElseThrow();
        avis.setEstModere(true);
        avisRepository.save(avis);
    }

    public List<Avis> getAvisApprouves(Long articleId) {
        return avisRepository.findByArticleIdAndEstModereTrue(articleId);
    }
    public void changerStatut(Long id, StatutAvis statut) {
        Avis avis = avisRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Avis introuvable"));
        avis.setStatut(statut);
        avisRepository.save(avis);
    }

    // ✅ Nouvelle méthode ajoutée
    public void supprimerAvis(Long id) {
        if (!avisRepository.existsById(id)) {
            throw new RuntimeException("Avis introuvable");
        }
        avisRepository.deleteById(id);
    }
    // Crée une exception personnalisée dans ton dossier exceptions
public class DejaVoteException extends RuntimeException {
    public DejaVoteException(String message) {
        super(message);
    }
}

   
}