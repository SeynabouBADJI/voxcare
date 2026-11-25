package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    // Les 6 notes (1 à 10)
    private int noteAccessibilite;
    private int noteUtilite;
    private int noteImpactPositif;
    private int noteImpactNegatif;
    private int noteImpressionGenerale;
    private int noteRecommandation;

    @Column(columnDefinition = "TEXT")
    private String commentaire;

    // Anti-spam : IP hachée
    @Column(length = 255)
    private String ipHash;

    private LocalDateTime dateAvis;

    // Modération
    private boolean estModere = false;
}