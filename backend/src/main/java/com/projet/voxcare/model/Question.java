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
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    @Column(columnDefinition = "TEXT")
    private String reponse; 

    @ManyToOne
    @JoinColumn(name = "langue_id")
    private Langue langue;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User auteur; // L'utilisateur qui a posé la question

    // Numéro de téléphone haché pour la confidentialité
    @Column(length = 255)
    private String numeroTelephoneHash;

    private LocalDateTime dateAppel;

    private boolean estTraitee = false;
}