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
public class Diffusion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "article_id")
    private Article article;

    @Enumerated(EnumType.STRING)
    private CanalDiffusion canal;

    @ManyToOne
    @JoinColumn(name = "zone_id")
    private Zone zone;

    private int nombreEcoutes = 0;
    private int nombreAppels = 0;

    private LocalDateTime dateDiffusion;
}