package com.projet.voxcare.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    @Column(columnDefinition = "TEXT")
    private String resume;

    @Column(columnDefinition = "TEXT")
    private String contenu;

    private LocalDateTime dateCreation;
    private LocalDateTime datePublication;

    private boolean estPublie = false;

    // Relations
    @ManyToOne
    @JoinColumn(name = "domaine_id")
    private Domaine domaine;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "soumission_id")
    private Soumission soumission;

    @JsonIgnore
    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL)
    private List<Traduction> traductions;

    @JsonIgnore
    @OneToMany(mappedBy = "article", cascade = CascadeType.ALL)
    private List<Avis> avis;

    @Column(name = "est_a_la_une", columnDefinition = "boolean default false")
    private boolean estALaUne = false;

}