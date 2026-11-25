package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Traduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    @ManyToOne
    @JoinColumn(name = "langue_id")
    private Langue langue;

    @Column(columnDefinition = "TEXT")
    private String titreTraduit;

    @Column(columnDefinition = "TEXT")
    private String contenuTraduit;

    private String audioUrl; // Lien vers Cloudinary/S3

    private boolean estValidee = false;

    // Agent qui a fait la traduction
    @ManyToOne
    @JoinColumn(name = "agent_id")
    private User agent;
}