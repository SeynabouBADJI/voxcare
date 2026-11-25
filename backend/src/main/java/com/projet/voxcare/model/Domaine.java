package com.projet.voxcare.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Domaine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom; // Ex: "Santé mentale", "Nutrition"

    // Relation parent/enfant (auto-référence)
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Domaine parent;

    @JsonIgnore
    @OneToMany(mappedBy = "parent")
    private List<Domaine> sousDomaines;
}