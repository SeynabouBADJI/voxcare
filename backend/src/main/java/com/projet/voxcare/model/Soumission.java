package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Soumission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateSoumission;

    @Enumerated(EnumType.STRING)
    private StatutSoumission statut = StatutSoumission.RECUE;

    // Sujet
    @ManyToOne
    @JoinColumn(name = "domaine_id")
    private Domaine domaine;

    // Ciblage
    @ManyToMany
    @JoinTable(
        name = "soumission_zones",
        joinColumns = @JoinColumn(name = "soumission_id"),
        inverseJoinColumns = @JoinColumn(name = "zone_id")
    )
    private List<Zone> zonesVisees;

    @ManyToMany
    @JoinTable(
        name = "soumission_langues",
        joinColumns = @JoinColumn(name = "soumission_id"),
        inverseJoinColumns = @JoinColumn(name = "langue_id")
    )
    private List<Langue> languesSouhaitees;

    
    
    @Column(nullable = false)
    private String titre;

    
    @Column(columnDefinition = "TEXT")
    private String resume;

    @Column(columnDefinition = "TEXT")
    private String informationDetaillee;

    // Qui a soumis ?
    @ManyToOne
    @JoinColumn(name = "professionnel_id")
    private User professionnel;

    // Lien vers l'article généré (si la soumission est validée)
    @OneToOne(mappedBy = "soumission")
    private Article article;
}