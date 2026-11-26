package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Les notes (1 à 10)
    private int noteAccessibilite;
    private int noteUtilite;
    private int noteImpactPositif;
    private int noteImpactNegatif;
    private int noteImpressionGenerale;
    private int noteRecommandation;

    @Column(columnDefinition = "TEXT")
    private String commentaire;

    // Anti-spam & Modération
    @Column(name = "ip_hash")
    private String ipHash; // On ne stocke JAMAIS l'IP en clair

    @Column(name = "token_navigateur")
    private String tokenNavigateur; // Optionnel : un ID généré par le front

    @Enumerated(EnumType.STRING)
    private StatutAvis statut = StatutAvis.EN_ATTENTE; // EN_ATTENTE, APPROUVE, REJETE

    @Column(name = "est_modere")
    private boolean estModere = false; 


    private LocalDateTime dateCreation = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "article_id")
    @JsonIgnore // 👈 Empêche de renvoyer l'article à l'intérieur de l'avis
    private Article article;
}